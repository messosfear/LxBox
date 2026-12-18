package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.util.Log;
import io.nekohasekai.libbox.CommandClient;
import io.nekohasekai.libbox.CommandClientOptions;
import io.nekohasekai.libbox.OutboundGroup;
import io.nekohasekai.libbox.OutboundGroupItem;
import io.nekohasekai.libbox.OutboundGroupItemIterator;
import io.nekohasekai.libbox.OutboundGroupIterator;
import io.nekohasekai.libbox.StringIterator;
import io.nekohasekai.libbox.TaildropFile;
import io.nekohasekai.libbox.TaildropFileIterator;
import io.nekohasekai.libbox.TaildropInbox;
import io.nekohasekai.libbox.TaildropInboxHandler;
import io.nekohasekai.libbox.TaildropInboxSubscription;
import io.nekohasekai.libbox.TaildropReceivingFile;
import io.nekohasekai.libbox.TaildropReceivingFileIterator;
import io.nekohasekai.libbox.TailscaleEndpointStatus;
import io.nekohasekai.libbox.TailscalePeer;
import io.nekohasekai.libbox.TailscalePeerIterator;
import io.nekohasekai.libbox.TailscaleUserGroup;
import io.nekohasekai.libbox.TailscaleUserGroupIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nCommandClientShared.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommandClientShared.kt\ncom/leadaxe/lxbox/vpn/CommandClientSharedKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,427:1\n1#2:428\n*E\n"})
public final class CommandClientSharedKt {
   @NotNull
   public static final String CC_LOG_TAG = "BoxCommandClient";
   @NotNull
   private static final String TAG = "BoxCommandClient";
   private static final int QUEUE_MAX = 4096;

   public static final void disconnectClient(@NotNull AtomicReference<CommandClient> ref, @NotNull String reason) {
      Intrinsics.checkNotNullParameter(ref, "ref");
      Intrinsics.checkNotNullParameter(reason, "reason");
      CommandClient var10000 = (CommandClient)ref.getAndSet(null);
      if (var10000 != null) {
         CommandClient var2 = var10000;

         Object var3;
         try {
            int $i$a$_runCatching_CommandClientSharedKt$disconnectClient$1_1_72_0 = 0;
            var2.disconnect();
            var3 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            var3 = KotlinResult.ok(ResultKt.createFailure(var6));
         }

         Throwable var9 = KotlinResult.exceptionOrNull(var3);
         if (var9 != null) {
            var3 = var9;
            int $i$a$_onFailure_CommandClientSharedKt$disconnectClient$2_3_73_0 = 0;
            Log.w("BoxCommandClient", "disconnect(" + reason + ") failed: " + ((Throwable)var3).getMessage());
         }

         KotlinResult.box(var3);
      }
   }

   @Nullable
   public static final CommandClient ensureUnaryClient(@NotNull AtomicReference<CommandClient> ref) {
      Object var9 = null;
      Intrinsics.checkNotNullParameter(ref, "ref");
      CommandClient var1 = (CommandClient)ref.get();
      if (var1 != null) {
         int $i$a$_let_CommandClientSharedKt$ensureUnaryClient$1_1_80_0 = 0;
         return var1;
      } else {
         try {
            int $i$a$_runCatching_CommandClientSharedKt$ensureUnaryClient$2_2_81_0 = 0;
            CommandClientOptions options_2 = new CommandClientOptions();
            CommandClient client_2 = new CommandClient(new CcPingHandler(), options_2);
            client_2.connect();
            CommandClient var10000;
            if (ref.compareAndSet(null, client_2)) {
               var10000 = client_2;
            } else {
               CommandClient var4 = client_2;

               try {
                  int $i$a$_runCatching_CommandClientSharedKt$ensureUnaryClient$2$1_3_86_2 = 0;
                  var4.disconnect();
                  Object var14 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var7) {
                  Object var5 = KotlinResult.ok(ResultKt.createFailure(var7));
               }

               var10000 = (CommandClient)ref.get();
            }

            var9 = KotlinResult.ok(var10000);
         } catch (Throwable var8) {
            var9 = KotlinResult.ok(ResultKt.createFailure(var8));
         }

         Throwable var15 = KotlinResult.exceptionOrNull(var9);
         if (var15 == null) {
            var15 = (Throwable)var9;
         } else {
            Throwable it_4 = var15;
            int $i$a$_getOrElse_CommandClientSharedKt$ensureUnaryClient$3_4_87_0 = 0;
            Log.w("BoxCommandClient", "ensurePingClient failed: " + it_4.getMessage());
            var15 = null;
         }

         return (CommandClient)var15;
      }
   }

   @Nullable
   public static final CommandClient newCommandCallClient() {
      Object var0;
      try {
         int $i$a$_runCatching_CommandClientSharedKt$newCommandCallClient$1_1_93_0 = 0;
         CommandClient var1 = new CommandClient(new CcPingHandler(), new CommandClientOptions());
         int $i$a$_also_CommandClientSharedKt$newCommandCallClient$1$1_2_94_1 = 0;
         var1.connect();
         var0 = KotlinResult.ok(var1);
      } catch (Throwable var4) {
         var0 = KotlinResult.ok(ResultKt.createFailure(var4));
      }

      Throwable var10000 = KotlinResult.exceptionOrNull(var0);
      if (var10000 == null) {
         var10000 = (Throwable)var0;
      } else {
         Throwable it_3 = var10000;
         int $i$a$_getOrElse_CommandClientSharedKt$newCommandCallClient$2_3_95_0 = 0;
         Log.w("BoxCommandClient", "newCallClient failed: " + it_3.getMessage());
         var10000 = null;
      }

      return (CommandClient)var10000;
   }

   @NotNull
   public static final HashMap<String, Object> tailscaleEndpointMap(@NotNull TailscaleEndpointStatus e) {
      Intrinsics.checkNotNullParameter(e, "e");
      ArrayList groups = new ArrayList();
      TailscaleUserGroupIterator gi = e.userGroups();

      while (gi != null && gi.hasNext()) {
         TailscaleUserGroup var10000 = gi.next();
         if (var10000 != null) {
            TailscaleUserGroup g = var10000;
            ArrayList peers = new ArrayList();
            TailscalePeerIterator pi = g.peers();

            while (pi != null && pi.hasNext()) {
               TailscalePeer var35 = pi.next();
               if (var35 != null) {
                  TailscalePeer p = var35;
                  peers.add(tailscalePeerMap(p));
               }
            }

            Pair[] var25 = new Pair[4];
            var25[0] = TuplesKt.to("user_id", g.getUserID());
            String var10004 = g.getLoginName();
            if (var10004 == null) {
               var10004 = "";
            }

            var25[1] = TuplesKt.to("login_name", var10004);
            var10004 = g.getDisplayName();
            if (var10004 == null) {
               var10004 = "";
            }

            var25[2] = TuplesKt.to("display_name", var10004);
            var25[3] = TuplesKt.to("peers", peers);
            groups.add(MapsKt.mapOf(var25));
         }
      }

      HashMap m = new HashMap();
      Map var11 = m;
      String var18 = "tag";
      String var36 = e.getEndpointTag();
      if (var36 == null) {
         var36 = "";
      }

      String var26 = var36;
      var11.put(var18, var26);
      var11 = m;
      var18 = "backend_state";
      var36 = e.getBackendState();
      if (var36 == null) {
         var36 = "";
      }

      var26 = var36;
      var11.put(var18, var26);
      var11 = m;
      var18 = "state_text";
      var36 = e.getStateText();
      if (var36 == null) {
         var36 = "";
      }

      var26 = var36;
      var11.put(var18, var26);
      var11 = m;
      var18 = "auth_url";
      var36 = e.getAuthURL();
      if (var36 == null) {
         var36 = "";
      }

      var26 = var36;
      var11.put(var18, var26);
      var11 = m;
      var18 = "network_name";
      var36 = e.getNetworkName();
      if (var36 == null) {
         var36 = "";
      }

      var26 = var36;
      var11.put(var18, var26);
      var11 = m;
      var18 = "magic_dns_suffix";
      var36 = e.getMagicDNSSuffix();
      if (var36 == null) {
         var36 = "";
      }

      var26 = var36;
      var11.put(var18, var26);
      m.put("key_auth", e.getKeyAuth());
      TailscalePeer var42 = e.getSelf();
      if (var42 != null) {
         TailscalePeer it_1 = var42;
         int $i$a$_let_CommandClientSharedKt$tailscaleEndpointMap$1_1_154_0 = 0;
         m.put("self", tailscalePeerMap(it_1));
      }

      TailscalePeer var43 = e.getExitNode();
      if (var43 != null) {
         TailscalePeer it_2 = var43;
         int $i$a$_let_CommandClientSharedKt$tailscaleEndpointMap$2_2_155_0 = 0;
         m.put("exit_node", tailscalePeerMap(it_2));
      }

      m.put("user_groups", groups);
      ArrayList health = new ArrayList();
      StringIterator hi = e.health();

      while (hi != null && hi.hasNext()) {
         var36 = hi.next();
         if (var36 != null) {
            String it_3 = var36;
            int $i$a$_let_CommandClientSharedKt$tailscaleEndpointMap$3_3_160_0 = 0;
            health.add(it_3);
         }
      }

      m.put("health", health);
      m.put("can_share_files", e.getCanShareFiles());
      m.put("waiting_file_count", e.getWaitingFileCount());
      m.put("receiving_file_count", e.getReceivingFileCount());
      m.put("unread_file_count", e.getUnreadFileCount());
      return m;
   }

   @NotNull
   public static final Map<String, Object> tailscalePeerMap(@NotNull TailscalePeer p) {
      Intrinsics.checkNotNullParameter(p, "p");
      ArrayList ips = new ArrayList();
      StringIterator iter = p.tailscaleIPs();

      while (iter != null && iter.hasNext()) {
         String var10000 = iter.next();
         if (var10000 != null) {
            String it_1 = var10000;
            int $i$a$_let_CommandClientSharedKt$tailscalePeerMap$1_1_175_0 = 0;
            ips.add(it_1);
         }
      }

      Pair[] var3 = new Pair[18];
      String var10003 = p.getStableID();
      if (var10003 == null) {
         var10003 = "";
      }

      var3[0] = TuplesKt.to("stable_id", var10003);
      var10003 = p.getHostName();
      if (var10003 == null) {
         var10003 = "";
      }

      var3[1] = TuplesKt.to("host_name", var10003);
      var10003 = p.getDNSName();
      if (var10003 == null) {
         var10003 = "";
      }

      var3[2] = TuplesKt.to("dns_name", var10003);
      var10003 = p.getOS();
      if (var10003 == null) {
         var10003 = "";
      }

      var3[3] = TuplesKt.to("os", var10003);
      var3[4] = TuplesKt.to("online", p.getOnline());
      var3[5] = TuplesKt.to("exit_node", p.getExitNode());
      var3[6] = TuplesKt.to("exit_node_option", p.getExitNodeOption());
      var3[7] = TuplesKt.to("sharee_node", p.getShareeNode());
      var3[8] = TuplesKt.to("expired", p.getExpired());
      var3[9] = TuplesKt.to("key_expiry", p.getKeyExpiry());
      var3[10] = TuplesKt.to("last_seen", p.getLastSeen());
      var3[11] = TuplesKt.to("ips", ips);
      var10003 = p.getPath();
      if (var10003 == null) {
         var10003 = "";
      }

      var3[12] = TuplesKt.to("path", var10003);
      var10003 = p.getEndpoint();
      if (var10003 == null) {
         var10003 = "";
      }

      var3[13] = TuplesKt.to("endpoint", var10003);
      var10003 = p.getPeerRelay();
      if (var10003 == null) {
         var10003 = "";
      }

      var3[14] = TuplesKt.to("peer_relay", var10003);
      var10003 = p.getDERPRegionCode();
      if (var10003 == null) {
         var10003 = "";
      }

      var3[15] = TuplesKt.to("derp_region_code", var10003);
      var3[16] = TuplesKt.to("last_handshake", p.getLastHandshake());
      var3[17] = TuplesKt.to("can_receive_files", p.getCanReceiveFiles());
      return MapsKt.mapOf(var3);
   }

   @NotNull
   public static final Map<String, Object> taildropInboxMap(@NotNull TaildropInbox inbox, @NotNull String tag) {
      Intrinsics.checkNotNullParameter(inbox, "inbox");
      Intrinsics.checkNotNullParameter(tag, "tag");
      ArrayList files = new ArrayList();
      TaildropFileIterator fi = inbox.files();

      while (fi != null && fi.hasNext()) {
         TaildropFile var10000 = fi.next();
         if (var10000 != null) {
            TaildropFile f = var10000;
            Pair[] ri = new Pair[5];
            String var10004 = f.getName();
            if (var10004 == null) {
               var10004 = "";
            }

            ri[0] = TuplesKt.to("name", var10004);
            ri[1] = TuplesKt.to("size", f.getSize());
            var10004 = f.getSenderID();
            if (var10004 == null) {
               var10004 = "";
            }

            ri[2] = TuplesKt.to("sender_id", var10004);
            var10004 = f.getSenderName();
            if (var10004 == null) {
               var10004 = "";
            }

            ri[3] = TuplesKt.to("sender_name", var10004);
            ri[4] = TuplesKt.to("modified_at", f.getModifiedAt());
            files.add(MapsKt.mapOf(ri));
         }
      }

      ArrayList receiving = new ArrayList();
      TaildropReceivingFileIterator rix = inbox.receiving();

      while (rix != null && rix.hasNext()) {
         TaildropReceivingFile var18 = rix.next();
         if (var18 != null) {
            TaildropReceivingFile fx = var18;
            Pair[] var7 = new Pair[5];
            String var23 = fx.getName();
            if (var23 == null) {
               var23 = "";
            }

            var7[0] = TuplesKt.to("name", var23);
            var7[1] = TuplesKt.to("size", fx.getSize());
            var7[2] = TuplesKt.to("received_bytes", fx.getReceivedBytes());
            var23 = fx.getSenderID();
            if (var23 == null) {
               var23 = "";
            }

            var7[3] = TuplesKt.to("sender_id", var23);
            var23 = fx.getSenderName();
            if (var23 == null) {
               var23 = "";
            }

            var7[4] = TuplesKt.to("sender_name", var23);
            receiving.add(MapsKt.mapOf(var7));
         }
      }

      Pair[] var17;
      Pair[] var19;
      String var20;
      byte var10001;
      String var10002;
      label59: {
         var17 = new Pair[3];
         var19 = var17;
         var10001 = 0;
         var10002 = "tag";
         var20 = inbox.getEndpointTag();
         if (var20 != null) {
            String var8 = var20;
            String var13 = "tag";
            byte var12 = 0;
            int $i$a$_takeIf_CommandClientSharedKt$taildropInboxMap$1_1_227_0 = 0;
            boolean var14 = var8.length() > 0;
            var19 = var17;
            var10001 = var12;
            var10002 = var13;
            var20 = var14 ? var8 : null;
            if ((var14 ? var8 : null) != null) {
               break label59;
            }
         }

         var20 = tag;
      }

      var19[var10001] = TuplesKt.to(var10002, var20);
      var17[1] = TuplesKt.to("files", files);
      var17[2] = TuplesKt.to("receiving", receiving);
      return MapsKt.mapOf(var17);
   }

   @NotNull
   public static final Map<String, Object> serializeGroup(@NotNull OutboundGroup g) {
      Intrinsics.checkNotNullParameter(g, "g");
      ArrayList items = new ArrayList();
      OutboundGroupItemIterator gi = g.getItems();

      while (gi.hasNext()) {
         OutboundGroupItem item = gi.next();
         Pair[] var4 = new Pair[]{
            TuplesKt.to("tag", item.getTag()),
            TuplesKt.to("type", item.getType()),
            TuplesKt.to("urlTestDelay", item.getURLTestDelay()),
            TuplesKt.to("urlTestTime", item.getURLTestTime()),
            TuplesKt.to("penalties", item.getPenalties())
         };
         items.add(MapsKt.mapOf(var4));
      }

      Pair[] var5 = new Pair[]{
         TuplesKt.to("tag", g.getTag()),
         TuplesKt.to("type", g.getType()),
         TuplesKt.to("selectable", g.getSelectable()),
         TuplesKt.to("selected", g.getSelected()),
         TuplesKt.to("isExpand", g.getIsExpand()),
         TuplesKt.to("items", items),
         TuplesKt.to("itemsTotal", g.getItemsTotal()),
         TuplesKt.to("poolSize", g.getPoolSize()),
         TuplesKt.to("tolerance", g.getTolerance()),
         TuplesKt.to("hold", g.getHold()),
         TuplesKt.to("intervalSeconds", g.getIntervalSeconds()),
         TuplesKt.to("checkRunning", g.getCheckRunning()),
         TuplesKt.to("checkForced", g.getCheckForced()),
         TuplesKt.to("checkUrgent", g.getCheckUrgent()),
         TuplesKt.to("lastCheckTime", g.getLastCheckTime())
      };
      return MapsKt.mapOf(var5);
   }

   @Nullable
   public static final List<Map<String, Object>> getGroupsVia(@Nullable CommandClient client) {
      if (client == null) {
         int $i$a$_run_CommandClientSharedKt$getGroupsVia$1_1_282_0 = 0;
         Log.w("BoxCommandClient", "getGroups: no command client (paused/down)");
         return null;
      } else {
         Object var1;
         try {
            int $i$a$_runCatching_CommandClientSharedKt$getGroupsVia$2_2_286_0 = 0;
            ArrayList out_2 = new ArrayList();
            OutboundGroupIterator var10000 = client.getGroups();
            Intrinsics.checkNotNullExpressionValue(var10000, "getGroups(...)");
            OutboundGroupIterator it_2 = var10000;

            while (it_2.hasNext()) {
               OutboundGroup var10001 = it_2.next();
               Intrinsics.checkNotNullExpressionValue(var10001, "next(...)");
               out_2.add(serializeGroup(var10001));
            }

            var1 = KotlinResult.ok(out_2);
         } catch (Throwable var4) {
            var1 = KotlinResult.ok(ResultKt.createFailure(var4));
         }

         Throwable var9 = KotlinResult.exceptionOrNull(var1);
         if (var9 == null) {
            var9 = (Throwable)var1;
         } else {
            Throwable it_3 = var9;
            int $i$a$_getOrElse_CommandClientSharedKt$getGroupsVia$3_3_291_0 = 0;
            Log.d("BoxCommandClient", "getGroups unavailable: " + it_3.getMessage());
            var9 = null;
         }

         return (List<Map<String, Object>>)var9;
      }
   }

   @Nullable
   public static final Map<String, Object> getGroupVia(@Nullable CommandClient client, @NotNull String tag) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      if (client == null) {
         return null;
      } else if (tag.length() == 0) {
         return null;
      } else {
         Object var2;
         try {
            int $i$a$_runCatching_CommandClientSharedKt$getGroupVia$1_1_305_0 = 0;
            OutboundGroup var10000 = client.getGroup(tag);
            Intrinsics.checkNotNullExpressionValue(var10000, "getGroup(...)");
            var2 = KotlinResult.ok(serializeGroup(var10000));
         } catch (Throwable var5) {
            var2 = KotlinResult.ok(ResultKt.createFailure(var5));
         }

         Throwable var7 = KotlinResult.exceptionOrNull(var2);
         if (var7 == null) {
            var7 = (Throwable)var2;
         } else {
            Throwable it_2 = var7;
            int $i$a$_getOrElse_CommandClientSharedKt$getGroupVia$2_2_306_0 = 0;
            Log.d("BoxCommandClient", "getGroup unavailable: " + it_2.getMessage());
            var7 = null;
         }

         return (Map<String, Object>)var7;
      }
   }

   @Nullable
   public static final String taildropDeleteVia(@Nullable CommandClient client, @NotNull String tag, @NotNull String name) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(name, "name");
      if (client == null) {
         return "no command client";
      } else {
         Object var3;
         try {
            int $i$a$_runCatching_CommandClientSharedKt$taildropDeleteVia$1_1_315_0 = 0;
            client.deleteTaildropFile(tag, name);
            var3 = KotlinResult.ok(null);
         } catch (Throwable var6) {
            var3 = KotlinResult.ok(ResultKt.createFailure(var6));
         }

         Throwable var10000 = KotlinResult.exceptionOrNull(var3);
         if (var10000 == null) {
            var10000 = (Throwable)var3;
         } else {
            Throwable it_2 = var10000;
            int $i$a$_getOrElse_CommandClientSharedKt$taildropDeleteVia$2_2_316_0 = 0;
            Log.w("BoxCommandClient", "deleteTaildropFile failed");
            var10000 = it_2.getMessage();
            if (var10000 == null) {
               var10000 = "failed";
            }
         }

         return (String)var10000;
      }
   }

   @Nullable
   public static final String taildropCancelReceivingVia(@Nullable CommandClient client, @NotNull String tag, @NotNull String senderID, @NotNull String name) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(senderID, "senderID");
      Intrinsics.checkNotNullParameter(name, "name");
      if (client == null) {
         return "no command client";
      } else {
         Object var4;
         try {
            int $i$a$_runCatching_CommandClientSharedKt$taildropCancelReceivingVia$1_1_327_0 = 0;
            client.cancelTaildropReceiving(tag, senderID, name);
            var4 = KotlinResult.ok(null);
         } catch (Throwable var7) {
            var4 = KotlinResult.ok(ResultKt.createFailure(var7));
         }

         Throwable var10000 = KotlinResult.exceptionOrNull(var4);
         if (var10000 == null) {
            var10000 = (Throwable)var4;
         } else {
            Throwable it_2 = var10000;
            int $i$a$_getOrElse_CommandClientSharedKt$taildropCancelReceivingVia$2_2_328_0 = 0;
            Log.w("BoxCommandClient", "cancelTaildropReceiving failed");
            var10000 = it_2.getMessage();
            if (var10000 == null) {
               var10000 = "failed";
            }
         }

         return (String)var10000;
      }
   }

   @Nullable
   public static final Map<String, Object> taildropInboxOnceCall(@NotNull final String tag, long timeoutMs) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      CommandClient var10000 = newCommandCallClient();
      if (var10000 == null) {
         return null;
      } else {
         CommandClient client = var10000;
         final CountDownLatch latch = new CountDownLatch(1);
         final AtomicReference out = new AtomicReference(null);
         TaildropInboxSubscription sub = null;

         try {
            sub = client.subscribeTaildropInbox(tag, new TaildropInboxHandler() {
               public void onInboxUpdate(TaildropInbox inbox) {
                  var var2 = this;
                  CountDownLatch var3 = latch;
                  AtomicReference var4 = out;
                  String var5 = tag;

                  try {
                     CommandClientSharedKt $this$onInboxUpdate_u24lambda_u240_1 = (CommandClientSharedKt)var2;
                     int $i$a$_runCatching_CommandClientSharedKt$taildropInboxOnceCall$1$onInboxUpdate$1_1_343_0 = 0;
                     if (inbox != null && var3.getCount() != 0L) {
                        var4.set(CommandClientSharedKt.taildropInboxMap(inbox, var5));
                        var3.countDown();
                     }

                     $this$onInboxUpdate_u24lambda_u240_1 = KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var8) {
                     Object var6 = KotlinResult.ok(ResultKt.createFailure(var8));
                  }
               }

               public void onError(String message) {
                  var var2 = this;
                  CountDownLatch var3 = latch;

                  try {
                     CommandClientSharedKt $this$onError_u24lambda_u241_1 = (CommandClientSharedKt)var2;
                     int $i$a$_runCatching_CommandClientSharedKt$taildropInboxOnceCall$1$onError$1_1_351_0 = 0;
                     var3.countDown();
                     $this$onError_u24lambda_u241_1 = KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var6) {
                     Object var4 = KotlinResult.ok(ResultKt.createFailure(var6));
                  }
               }
            });
            latch.await(timeoutMs, TimeUnit.MILLISECONDS);
         } catch (Exception var22) {
            Log.w("BoxCommandClient", "taildropInboxOnce failed: " + var22.getClass().getSimpleName());
         } finally {
            if (sub != null) {
               TaildropInboxSubscription var9 = sub;

               Object var10;
               try {
                  int $i$a$_runCatching_CommandClientSharedKt$taildropInboxOnceCall$2_5_358_0 = 0;
                  var9.close();
                  var10 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var21) {
                  var10 = KotlinResult.ok(ResultKt.createFailure(var21));
               }

               KotlinResult.box(var10);
            }

            CommandClient var8 = client;

            try {
               int $i$a$_runCatching_CommandClientSharedKt$taildropInboxOnceCall$3_6_359_0 = 0;
               var8.disconnect();
               Object var25 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var20) {
               Object var24 = KotlinResult.ok(ResultKt.createFailure(var20));
            }
         }

         return (Map<String, Object>)out.get();
      }
   }
}
