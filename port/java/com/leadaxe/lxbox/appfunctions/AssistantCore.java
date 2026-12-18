package com.leadaxe.lxbox.appfunctions;

import com.leadaxe.lxbox.support.LxSuspendLambda1;
import com.leadaxe.lxbox.support.LxSuspendLambda2;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.leadaxe.lxbox.vpn.ConfigManager;
import com.leadaxe.lxbox.vpn.ConnTestInbound;
import com.leadaxe.lxbox.vpn.CoreSession;
import com.leadaxe.lxbox.vpn.ServiceCommandClient;
import com.leadaxe.lxbox.vpn.TunnelState;
import com.leadaxe.lxbox.vpn.VpnStatus;
import io.nekohasekai.libbox.CommandClient;
import io.nekohasekai.libbox.ConnectionTestAttr;
import io.nekohasekai.libbox.ConnectionTestAttrIterator;
import io.nekohasekai.libbox.ConnectionTestFinding;
import io.nekohasekai.libbox.ConnectionTestFindingIterator;
import io.nekohasekai.libbox.ConnectionTestHandler;
import io.nekohasekai.libbox.ConnectionTestRequest;
import io.nekohasekai.libbox.ConnectionTestResult;
import io.nekohasekai.libbox.ConnectionTestSession;
import io.nekohasekai.libbox.ConnectionTestStage;
import io.nekohasekai.libbox.Libbox;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@SourceDebugExtension({"SMAP\nAssistantCore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssistantCore.kt\ncom/leadaxe/lxbox/appfunctions/AssistantCore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,547:1\n1642#2,10:548\n1915#2:558\n1916#2:560\n1652#2:561\n1642#2,10:562\n1915#2:572\n1916#2:575\n1652#2:576\n777#2:577\n873#2,2:578\n1586#2:580\n1661#2,3:581\n1205#2,2:584\n1282#2,4:586\n1205#2,2:590\n1282#2,4:592\n1586#2:596\n1661#2,2:597\n1663#2:600\n1#3:559\n1#3:573\n1#3:574\n1#3:599\n*S KotlinDebug\n*F\n+ 1 AssistantCore.kt\ncom/leadaxe/lxbox/appfunctions/AssistantCore\n*L\n103#1:548,10\n103#1:558\n103#1:560\n103#1:561\n126#1:562,10\n126#1:572\n126#1:575\n126#1:576\n185#1:577\n185#1:578,2\n186#1:580\n186#1:581,3\n189#1:584,2\n189#1:586,4\n195#1:590,2\n195#1:592,4\n199#1:596\n199#1:597,2\n199#1:600\n103#1:559\n126#1:574\n*E\n"})
public final class AssistantCore {
   @NotNull
   public static final AssistantCore INSTANCE = new AssistantCore();
   @NotNull
   private static final String TAG = "AssistantCore";
   public static final long CHECK_URL_TIMEOUT_MS = 20000L;
   @NotNull
   private static final String TRACE_URL = "https://1.1.1.1/cdn-cgi/trace";
   private static final int TRACE_TIMEOUT_MS = 10000;
   private static final int TRACE_MAX_BYTES = 4096;
   @NotNull
   private static final String USER_AGENT = "LxBox";
   private static final long TAILSCALE_SNAPSHOT_MS = 2000L;
   private static final int DEPTH_HTTP = 0;
   @NotNull
   private static final AtomicBoolean checkRunning = new AtomicBoolean(false);

   private AssistantCore() {
   }

   private final boolean tunnelUp() {
      return TunnelState.INSTANCE.getStatus() == VpnStatus.Started;
   }

   private final ParsedIndex requireIndex(String indexJson) {
      ParsedIndex var10000 = AssistantLogic.INSTANCE.parseIndex(indexJson);
      if (var10000 == null) {
         throw new AssistantError("invalid_argument", "The index is empty or not valid JSON.");
      } else {
         return var10000;
      }
   }

   private final ServiceCommandClient requireCore() {
      if (!this.tunnelUp()) {
         throw new AssistantError("vpn_off", "The VPN is off. Start it first.");
      } else {
         ServiceCommandClient var10000 = CoreSession.INSTANCE.getClient();
         if (var10000 == null) {
            throw new AssistantError("core_error", "The VPN core is not reachable yet. Try again in a few seconds.");
         } else {
            return var10000;
         }
      }
   }

   private final Map<String, AssistantCore.LiveGroup> liveGroups() {
      if (!this.tunnelUp()) {
         return null;
      } else {
         ServiceCommandClient var10000 = CoreSession.INSTANCE.getClient();
         if (var10000 != null) {
            List var30 = var10000.groups();
            if (var30 != null) {
               List raw = var30;
               LinkedHashMap out = new LinkedHashMap();

               for (Map g : (Map)raw) {
                  Object total = g.get("tag");
                  String var31 = total instanceof String ? (String)total : null;
                  if ((total instanceof String ? (String)total : null) != null) {
                     String tag = var31;
                     total = g.get("items");
                     List var32 = total instanceof List ? (List)total : null;
                     if ((total instanceof List ? (List)total : null) == null) {
                        var32 = CollectionsKt.emptyList();
                     }

                     total = var32;
                     int $i$f$mapNotNull_1_103 = 0;
                     var destination_2 = new ArrayList();
                     int $i$f$mapNotNullTo_2_548 = 0;
                     int $i$f$forEach_3_557 = 0;

                     for (Object element_3 : total) {
                        int $i$a$_forEach_CollectionsKt___CollectionsKt$mapNotNullTo$1_4_558_2 = 0;
                        Map it_6 = (Map)element_3;
                        int $i$a$_mapNotNull_AssistantCore$liveGroups$items$1_6_557_0 = 0;
                        Object var20 = it_6.get("tag");
                        String var33 = var20 instanceof String ? (String)var20 : null;
                        if ((var20 instanceof String ? (String)var20 : null) != null) {
                           Object it_4 = var33;
                           int $i$a$_let_CollectionsKt___CollectionsKt$mapNotNullTo$1$1_5_559_4 = 0;
                           destination_2.add(it_4);
                        }
                     }

                     List items = (List)destination_2;
                     Object var9 = g.get("itemsTotal");
                     int totalx = (var9 instanceof Number ? (Number)var9 : null) != null
                        ? (var9 instanceof Number ? (Number)var9 : null).intValue()
                        : items.size();
                     Map var26 = out;
                     AssistantCore.LiveGroup var34;
                     destination_2 = (Collection)g.get("selected");
                     String var10003 = (String)destination_2 instanceof String ? (String)destination_2 : null;
                     if (((String)destination_2 instanceof String ? (String)destination_2 : null) == null) {
                        var10003 = "";
                     }

                     boolean var10005 = items.size() >= totalx;
                     destination_2 = (Collection)g.get("selectable");
                     var34 = new AssistantCore.LiveGroup(
                        tag,
                        var10003,
                        items,
                        var10005,
                        ((Boolean)destination_2 instanceof Boolean ? (Boolean)destination_2 : null) != null
                           ? (Boolean)destination_2 instanceof Boolean ? (Boolean)destination_2 : null
                           : false
                     );
                     var9 = var34;
                     var26.put(tag, var9);
                  }
               }

               return out;
            }
         }

         return null;
      }
   }

   private final List<String> configMembers(String tag) {
      AssistantCore var2 = this;

      Object $this$configMembers_u24lambda_u240_1;
      try {
         $this$configMembers_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_AssistantCore$configMembers$1_1_118_0 = 0;
         JSONArray var10000 = new JSONObject(ConfigManager.INSTANCE.load()).optJSONArray("outbounds");
         List var34;
         if (var10000 == null) {
            var34 = null;
         } else {
            JSONArray arr_1 = var10000;
            int i_1 = 0;
            int var7 = arr_1.length();

            while (true) {
               if (i_1 >= var7) {
                  var34 = null;
                  break;
               }

               JSONObject var31 = arr_1.optJSONObject(i_1);
               if (var31 != null) {
                  JSONObject o_1 = var31;
                  if (Intrinsics.areEqual(o_1.optString("tag"), tag)) {
                     String type_1 = o_1.optString("type");
                     if (!Intrinsics.areEqual(type_1, "selector") && !Intrinsics.areEqual(type_1, "urltest")) {
                        var34 = null;
                        break;
                     }

                     var10000 = o_1.optJSONArray("outbounds");
                     if (var10000 == null) {
                        var34 = CollectionsKt.emptyList();
                        break;
                     }

                     JSONArray m_1 = var10000;
                     Iterable $this$mapNotNull_2 = (Iterable)RangesKt.until(0, m_1.length());
                     int $i$f$mapNotNull_2_126 = 0;
                     var destination_3 = new ArrayList();
                     int $i$f$mapNotNullTo_3_562 = 0;
                     int $i$f$forEach_4_571 = 0;
                     Iterator var18 = $this$mapNotNull_2.iterator();

                     while (var18.hasNext()) {
                        int element_4 = ((IntIterator)var18).nextInt();
                        int $i$a$_forEach_CollectionsKt___CollectionsKt$mapNotNullTo$1_5_572_3 = 0;
                        int $i$a$_mapNotNull_AssistantCore$configMembers$1$1_6_571_1 = 0;
                        String var24 = m_1.optString(element_4);
                        int $i$a$_takeIf_AssistantCore$configMembers$1$1$1_7_126_7 = 0;
                        Intrinsics.checkNotNull(var24);
                        String var33 = var24.length() > 0 ? var24 : null;
                        if (var33 != null) {
                           Object it_5 = var33;
                           int $i$a$_let_CollectionsKt___CollectionsKt$mapNotNullTo$1$1_8_574_5 = 0;
                           destination_3.add(it_5);
                        }
                     }

                     var34 = (List)destination_3;
                     break;
                  }
               }

               i_1++;
            }
         }

         $this$configMembers_u24lambda_u240_1 = (AssistantCore)KotlinResult.ok(var34);
      } catch (Throwable var29) {
         $this$configMembers_u24lambda_u240_1 = (AssistantCore)KotlinResult.ok(ResultKt.createFailure(var29));
      }

      return (List<String>)(KotlinResult.isFailure($this$configMembers_u24lambda_u240_1) ? null : $this$configMembers_u24lambda_u240_1);
   }

   private final String leafOf(Map<String, AssistantCore.LiveGroup> groups, String tag) {
      AssistantCore.LiveGroup var10000 = (AssistantCore.LiveGroup)groups.get(tag);
      if (var10000 != null) {
         String var7 = var10000.getSelected();
         if (var7 != null) {
            String cur = var7;
            String[] next = new String[]{tag};
            HashSet seen = SetsKt.hashSetOf(next);

            while (cur.length() > 0 && seen.add(cur)) {
               var10000 = (AssistantCore.LiveGroup)groups.get(cur);
               if (var10000 != null) {
                  String var9 = var10000.getSelected();
                  if (var9 != null) {
                     String nextx = var9;
                     if (nextx.length() != 0) {
                        cur = nextx;
                        continue;
                     }
                  }
               }
               break;
            }

            return cur;
         }
      }

      return "";
   }

   private final String resolveDirection(Map<String, AssistantCore.LiveGroup> live, String arg) {
      String a = StringsKt.trim(arg).toString();
      if (a.length() == 0) {
         return null;
      } else if (live != null ? live.containsKey(a) : false) {
         return a;
      } else {
         return live == null && this.configMembers(a) != null ? a : null;
      }
   }

   private final List<String> exitsOf(Map<String, AssistantCore.LiveGroup> live, String tag) {
      if (live != null) {
         AssistantCore.LiveGroup var10000 = (AssistantCore.LiveGroup)live.get(tag);
         if (var10000 != null) {
            List var3 = var10000.getMembers();
            if (var3 != null) {
               return var3;
            }
         }
      }

      List var4 = this.configMembers(tag);
      if (var4 == null) {
         var4 = CollectionsKt.emptyList();
      }

      return var4;
   }

   @Nullable
   public final Object overview(@NotNull Context ctx, @NotNull final String indexJson, @NotNull Continuation<? super Map<String, ? extends Object>> $completion) {
      return BuildersKt.withContext(
         (CoroutineContext)Dispatchers.getIO(),
         (Function2)(
            new LxSuspendLambda2(null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        ParsedIndex index = AssistantCore.INSTANCE.requireIndex(indexJson);
                        boolean up = AssistantCore.INSTANCE.tunnelUp();
                        Map live = AssistantCore.INSTANCE.liveGroups();
                        Iterable $this$map_1 = index.getDirections();
                        int $i$f$map_1_167 = 0;
                        var destination_2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_1, 10));
                        int $i$f$mapTo_2_548 = 0;

                        for (Object item_2 : $this$map_1) {
                           IndexDirection var13 = (IndexDirection)item_2;
                           int $i$a$_map_AssistantCore$overview$2$directions$1_3_550_0 = 0;
                           Pair[] var15 = new Pair[4];
                           var15[0] = TuplesKt.to("tag", AssistantLogic.clean$default(AssistantLogic.INSTANCE, var13.getTag(), 0, 2, null));
                           Pair[] var10000 = var15;
                           byte var10001 = 1;
                           String var10002 = "name";
                           AssistantLogic var10003 = AssistantLogic.INSTANCE;
                           CharSequence var16 = var13.getName();
                           Object var10004;
                           if (var16.length() == 0) {
                              AssistantLogic var17 = var10003;
                              String var18 = "name";
                              byte var19 = 1;
                              int $i$a$_ifEmpty_AssistantCore$overview$2$directions$1$1_4_170_3 = 0;
                              String var22 = var13.getTag();
                              var10000 = var15;
                              var10001 = var19;
                              var10002 = var18;
                              var10003 = var17;
                              var10004 = var22;
                           } else {
                              var10004 = var16;
                           }

                           var10000[var10001] = TuplesKt.to(var10002, AssistantLogic.clean$default(var10003, (String)var10004, 0, 2, null));
                           var15[2] = TuplesKt.to("exit_count", Boxing.boxInt(AssistantCore.INSTANCE.exitsOf(live, var13.getTag()).size()));
                           var15[3] = TuplesKt.to(
                              "current_exit",
                              live != null
                                 ? AssistantLogic.clean$default(AssistantLogic.INSTANCE, AssistantCore.INSTANCE.leafOf(live, var13.getTag()), 0, 2, null)
                                 : ""
                           );
                           destination_2.add(MapsKt.mapOf(var15));
                        }

                        List directions = (List)destination_2;
                        Pair[] var24 = new Pair[]{
                           TuplesKt.to("vpn_status", AppFunctionsLogic.INSTANCE.statusValue(TunnelState.INSTANCE.getStatus())),
                           TuplesKt.to("default_route", AssistantLogic.INSTANCE.normalizeTarget(index.getRouteFinal())),
                           TuplesKt.to("directions", directions),
                           TuplesKt.to("connections", AssistantCore.INSTANCE.connections(index, up))
                        };
                        return MapsKt.mapOf(var24);
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, ? extends Object>> p2) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            }
         ),
         $completion
      );
   }

   private final List<Map<String, Object>> connections(ParsedIndex index, boolean up) {
      Object var74 = null;
      ServiceCommandClient cc = up ? CoreSession.INSTANCE.getClient() : null;
      Iterable $this$filter_1 = index.getConnections();
      int $i$f$filter_1_185 = 0;
      var destination_2 = new ArrayList();
      int $i$f$filterTo_2_577 = 0;

      for (Object element_2 : $this$filter_1) {
         IndexConnection it_3 = (IndexConnection)element_2;
         int $i$a$_filter_AssistantCore$connections$active$1_3_578_0 = 0;
         if (it_3.getEnabled()) {
            destination_2.add(element_2);
         }
      }

      List active = (List)destination_2;
      Iterable $this$map_4 = active;
      int $i$f$map_4_186 = 0;
      var destination_5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_4, 10));
      int $i$f$mapTo_5_580 = 0;

      for (Object item_5 : $this$map_4) {
         IndexConnection var47 = (IndexConnection)item_5;
         int $i$a$_map_AssistantCore$connections$types$1_6_582_0 = 0;
         destination_5.add(var47.getType());
      }

      Set types = CollectionsKt.toSet((Iterable & List)destination_5);
      Map wg = cc == null || !types.contains("wireguard") && !types.contains("amneziawg") ? null : cc.endpointStates();
      Map var10000;
      if (cc != null && types.contains("tailscale")) {
         List var69 = cc.tailscaleSnapshot(2000L);
         if (var69 != null) {
            Iterable $this$associate_7 = var69;
            $i$f$mapTo_5_580 = 0;
            int capacity_7 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate_7, 10)), 16);
            Map destination_8 = new LinkedHashMap(capacity_7);
            int $i$f$associateTo_8_585 = 0;

            for (Object element_8 : $this$associate_7) {
               Map it_9 = (Map)element_8;
               int $i$a$_associate_AssistantCore$connections$ts$1_9_587_0 = 0;
               Object var20 = it_9.get("tag");
               String var70 = var20 instanceof String ? (String)var20 : null;
               if ((var20 instanceof String ? (String)var20 : null) == null) {
                  var70 = "";
               }

               var20 = it_9.get("backend_state");
               String var10001 = var20 instanceof String ? (String)var20 : null;
               if ((var20 instanceof String ? (String)var20 : null) == null) {
                  var10001 = "";
               }

               Pair var58 = TuplesKt.to(var70, var10001);
               destination_8.put(var58.getFirst(), var58.getSecond());
            }

            var10000 = destination_8;
         } else {
            var10000 = null;
         }
      } else {
         var10000 = null;
      }

      Map ts = var10000;
      if (cc != null && types.contains("openconnect")) {
         Object var38 = cc.openConnectSnapshot().get("endpoints");
         List var72 = var38 instanceof List ? (List)var38 : null;
         if ((var38 instanceof List ? (List)var38 : null) != null) {
            Iterable $this$associate_10 = var72;
            int $i$f$associate_10_195 = 0;
            int capacity_10 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate_10, 10)), 16);
            Map destination_11 = new LinkedHashMap(capacity_10);
            int $i$f$associateTo_11_591 = 0;

            for (Object element_11 : $this$associate_10) {
               Map it_12 = (Map)element_11;
               int $i$a$_associate_AssistantCore$connections$oc$1_12_593_0 = 0;
               Object var21 = it_12.get("tag");
               String var73 = var21 instanceof String ? (String)var21 : null;
               if ((var21 instanceof String ? (String)var21 : null) == null) {
                  var73 = "";
               }

               var21 = it_12.get("state");
               String var76 = var21 instanceof String ? (String)var21 : null;
               if ((var21 instanceof String ? (String)var21 : null) == null) {
                  var76 = "";
               }

               Pair var62 = TuplesKt.to(var73, var76);
               destination_11.put(var62.getFirst(), var62.getSecond());
            }

            var10000 = destination_11;
         } else {
            var10000 = null;
         }
      } else {
         var10000 = null;
      }

      Map oc = var10000;
      Iterable $this$map_13 = index.getConnections();
      $i$f$mapTo_5_580 = 0;
      var destination_14 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_13, 10));
      int $i$f$mapTo_14_596 = 0;

      for (Object item_14 : $this$map_13) {
         IndexConnection var56;
         label135: {
            label134: {
               var56 = (IndexConnection)item_14;
               int $i$a$_map_AssistantCore$connections$1_15_598_0 = 0;
               String var59 = var56.getType();
               switch (var59.hashCode()) {
                  case -940771008:
                     if (!var59.equals("wireguard")) {
                        break label134;
                     }
                     break;
                  case -910128288:
                     if (var59.equals("openconnect")) {
                        var74 = oc != null ? (String)oc.get(var56.getId()) : null;
                        break label135;
                     }
                     break label134;
                  case -688029601:
                     if (!var59.equals("amneziawg")) {
                        break label134;
                     }
                     break;
                  case -57604358:
                     if (var59.equals("tailscale")) {
                        var74 = ts != null ? (String)ts.get(var56.getId()) : null;
                        break label135;
                     }
                  default:
                     break label134;
               }

               var74 = wg != null ? (String)wg.get(var56.getId()) : null;
               break label135;
            }

            var74 = null;
         }

         String coreState_15 = (String)var74;
         Pair[] var60 = new Pair[5];
         var60[0] = TuplesKt.to("id", AssistantLogic.clean$default(AssistantLogic.INSTANCE, var56.getId(), 0, 2, null));
         Pair[] var75 = var60;
         byte var77 = 1;
         String var10002 = "name";
         AssistantLogic var10003 = AssistantLogic.INSTANCE;
         CharSequence var66 = var56.getName();
         Object var10004;
         if (var66.length() == 0) {
            AssistantLogic var68 = var10003;
            String var22 = "name";
            byte var23 = 1;
            int $i$a$_ifEmpty_AssistantCore$connections$1$1_16_208_15 = 0;
            String var26 = var56.getId();
            var75 = var60;
            var77 = var23;
            var10002 = var22;
            var10003 = var68;
            var10004 = var26;
         } else {
            var10004 = var66;
         }

         var75[var77] = TuplesKt.to(var10002, AssistantLogic.clean$default(var10003, (String)var10004, 0, 2, null));
         var60[2] = TuplesKt.to("type", var56.getType());
         var60[3] = TuplesKt.to("enabled", var56.getEnabled());
         var60[4] = TuplesKt.to("state", AssistantLogic.INSTANCE.connectionState(var56.getType(), var56.getEnabled(), up && cc != null, coreState_15));
         destination_14.add(MapsKt.mapOf(var60));
      }

      return (List<Map<String, Object>>)destination_14;
   }

   @Nullable
   public final Object listExits(
      @NotNull Context ctx,
      @NotNull final String direction,
      @Nullable final String query,
      @NotNull Continuation<? super Map<String, ? extends Object>> $completion
   ) {
      return BuildersKt.withContext(
         (CoroutineContext)Dispatchers.getIO(),
         (Function2)(
            new LxSuspendLambda2(null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        Map live = AssistantCore.INSTANCE.liveGroups();
                        String var10000 = AssistantCore.INSTANCE.resolveDirection(live, direction);
                        if (var10000 == null) {
                           throw new AssistantError("not_found", "No such direction.");
                        }

                        String tag = var10000;
                        ExitFilterResult r = AssistantLogic.filterExits$default(
                           AssistantLogic.INSTANCE, AssistantCore.INSTANCE.exitsOf(live, tag), query, 0, 4, null
                        );
                        Pair[] var5 = new Pair[]{
                           TuplesKt.to("direction", AssistantLogic.clean$default(AssistantLogic.INSTANCE, tag, 0, 2, null)),
                           TuplesKt.to("exits", r.getExits()),
                           TuplesKt.to("total", Boxing.boxInt(r.getTotal())),
                           TuplesKt.to("truncated", Boxing.boxBoolean(r.getTruncated()))
                        };
                        return MapsKt.mapOf(var5);
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, ? extends Object>> p2) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            }
         ),
         $completion
      );
   }

   @Nullable
   public final Object selectExit(
      @NotNull Context ctx,
      @NotNull final String direction,
      @NotNull final String exit,
      @NotNull Continuation<? super Map<String, ? extends Object>> $completion
   ) {
      return BuildersKt.withContext(
         (CoroutineContext)Dispatchers.getIO(),
         (Function2)(
            new LxSuspendLambda2(null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        ServiceCommandClient cc = AssistantCore.INSTANCE.requireCore();
                        Map var10000 = AssistantCore.INSTANCE.liveGroups();
                        if (var10000 == null) {
                           throw new AssistantError("core_error", "The VPN core is not reachable yet. Try again in a few seconds.");
                        } else {
                           Map live = var10000;
                           String group = AssistantCore.INSTANCE.resolveDirection(live, direction);
                           if (group != null) {
                              int $i$a$_takeIf_AssistantCore$selectExit$2$tag$1_1_240_0 = 0;
                              String member = live.containsKey(group) ? group : null;
                              if (member != null) {
                                 AssistantCore.LiveGroup groupx = (AssistantCore.LiveGroup)MapsKt.getValue(live, member);
                                 Iterable var8 = groupx.getMembers();
                                 String var19 = exit;
                                 boolean var10 = false;
                                 Iterator var11 = var8.iterator();

                                 while (true) {
                                    if (var11.hasNext()) {
                                       Object element_2 = var11.next();
                                       String it_3 = (String)element_2;
                                       int $i$a$_firstOrNull_AssistantCore$selectExit$2$member$1_3_549_0 = 0;
                                       if (!Intrinsics.areEqual(it_3, var19)) {
                                          continue;
                                       }

                                       var10000 = (Map)element_2;
                                       break;
                                    }

                                    var10000 = null;
                                    break;
                                 }

                                 String var29 = (String)var10000;
                                 if ((String)var10000 == null) {
                                    Iterable var20 = groupx.getMembers();
                                    String var21 = exit;
                                    int $i$f$firstOrNull_4_245 = 0;
                                    Iterator var25 = var20.iterator();

                                    while (true) {
                                       if (!var25.hasNext()) {
                                          var10000 = null;
                                          break;
                                       }

                                       Object element_4 = var25.next();
                                       String it_5 = (String)element_4;
                                       int $i$a$_firstOrNull_AssistantCore$selectExit$2$member$2_5_551_0 = 0;
                                       if (Intrinsics.areEqual(AssistantLogic.clean$default(AssistantLogic.INSTANCE, it_5, 0, 2, null), var21)) {
                                          var10000 = (Map)element_4;
                                          break;
                                       }
                                    }

                                    var29 = (String)var10000;
                                    if ((String)var10000 == null) {
                                       throw new AssistantError("not_found", "No such exit in this direction.");
                                    }
                                 }

                                 member = var29;
                                 if (!groupx.getSelectable()) {
                                    throw new AssistantError("invalid_argument", "This direction picks its exit automatically.");
                                 }

                                 boolean changed = !Intrinsics.areEqual(groupx.getSelected(), member);
                                 if (changed) {
                                    String var31 = cc.selectOutbound(member, member);
                                    if (var31 != null) {
                                       String it_6 = var31;
                                       int $i$a$_let_AssistantCore$selectExit$2$1_6_252_0 = 0;
                                       throw new AssistantError("core_error", AssistantLogic.INSTANCE.cleanError(it_6));
                                    }
                                 }

                                 Pair[] var18 = new Pair[]{
                                    TuplesKt.to("direction", AssistantLogic.clean$default(AssistantLogic.INSTANCE, member, 0, 2, null)),
                                    TuplesKt.to("exit", AssistantLogic.clean$default(AssistantLogic.INSTANCE, member, 0, 2, null)),
                                    TuplesKt.to("changed", Boxing.boxBoolean(changed))
                                 };
                                 return MapsKt.mapOf(var18);
                              }
                           }

                           throw new AssistantError("not_found", "No such direction.");
                        }
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, ? extends Object>> p2) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            }
         ),
         $completion
      );
   }

   @Nullable
   public final Object checkExit(
      @NotNull Context ctx, @NotNull final String direction, @NotNull Continuation<? super Map<String, ? extends Object>> $completion
   ) {
      return BuildersKt.withContext(
         (CoroutineContext)Dispatchers.getIO(),
         (Function2)(
            new LxSuspendLambda2(null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        if (!AssistantCore.INSTANCE.tunnelUp()) {
                           return AssistantCore.exitCheck$default(
                              AssistantCore.INSTANCE, "vpn_off", null, null, null, "The VPN is off. Start it first.", 14, null
                           );
                        } else {
                           ServiceCommandClient cc = AssistantCore.INSTANCE.requireCore();
                           Map live = AssistantCore.INSTANCE.liveGroups();
                           String exit = AssistantCore.INSTANCE.resolveDirection(live, direction);
                           if (exit != null) {
                              int $i$a$_takeIf_AssistantCore$checkExit$2$tag$1_1_273_0 = 0;
                              String r = live == null || live.containsKey(exit) ? exit : null;
                              if (r != null) {
                                 String var10000;
                                 label81: {
                                    if (live != null) {
                                       $i$a$_takeIf_AssistantCore$checkExit$2$tag$1_1_273_0 = 0;
                                       var10000 = AssistantLogic.clean$default(AssistantLogic.INSTANCE, AssistantCore.INSTANCE.leafOf(live, r), 0, 2, null);
                                       if (var10000 != null) {
                                          break label81;
                                       }
                                    }

                                    var10000 = "";
                                 }

                                 exit = var10000;
                                 Map rx = cc.getUrlViaOutbound(r, "https://1.1.1.1/cdn-cgi/trace", 10000, 4096, "LxBox");
                                 Object var16 = rx.get("error");
                                 var10000 = var16 instanceof String ? (String)var16 : null;
                                 if ((var16 instanceof String ? (String)var16 : null) == null) {
                                    var10000 = "";
                                 }

                                 String err = var10000;
                                 if (AssistantLogic.INSTANCE.isCoreTransportError(err)) {
                                    throw new AssistantError("core_error", "The VPN core is not reachable yet. Try again in a few seconds.");
                                 }

                                 if (err.length() > 0) {
                                    return AssistantCore.exitCheck$default(
                                       AssistantCore.INSTANCE, "failed", null, null, exit, AssistantLogic.INSTANCE.cleanError(err), 6, null
                                    );
                                 }

                                 AssistantLogic var20 = AssistantLogic.INSTANCE;
                                 Object var17 = rx.get("content");
                                 Pair var8 = var20.parseTrace(var17 instanceof String ? (String)var17 : null);
                                 String ip = (String)var8.component1();
                                 String country = (String)var8.component2();
                                 if (ip.length() == 0 && country.length() == 0) {
                                    Object var12 = rx.get("status");
                                    int status = (var12 instanceof Number ? (Number)var12 : null) != null
                                       ? (var12 instanceof Number ? (Number)var12 : null).intValue()
                                       : 0;
                                    return AssistantCore.exitCheck$default(
                                       AssistantCore.INSTANCE,
                                       "failed",
                                       null,
                                       null,
                                       exit,
                                       "Unexpected answer from the check service (HTTP " + status + ").",
                                       6,
                                       null
                                    );
                                 }

                                 return AssistantCore.exitCheck$default(AssistantCore.INSTANCE, "ok", country, ip, exit, null, 16, null);
                              }
                           }

                           throw new AssistantError("not_found", "No such direction.");
                        }
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, ? extends Object>> p2) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            }
         ),
         $completion
      );
   }

   private final Map<String, Object> exitCheck(String outcome, String country, String ip, String exit, String error) {
      Pair[] var6 = new Pair[]{
         TuplesKt.to("outcome", outcome), TuplesKt.to("country", country), TuplesKt.to("ip", ip), TuplesKt.to("exit", exit), TuplesKt.to("error", error)
      };
      return MapsKt.mapOf(var6);
   }

   // $VF: synthetic method
   static Map exitCheck$default(AssistantCore var0, String var1, String var2, String var3, String var4, String var5, int var6, Object var7) {
      if ((var6 & 2) != 0) {
         var2 = "";
      }

      if ((var6 & 4) != 0) {
         var3 = "";
      }

      if ((var6 & 8) != 0) {
         var4 = "";
      }

      if ((var6 & 16) != 0) {
         var5 = "";
      }

      return var0.exitCheck(var1, var2, var3, var4, var5);
   }

   @Nullable
   public final Object findApps(
      @NotNull final Context ctx, @NotNull String query, @NotNull Continuation<? super List<? extends Map<String, ? extends Object>>> $completion
   ) {
      final String q = StringsKt.trim(query).toString();
      if (q.length() < 2) {
         throw new AssistantError("invalid_argument", "The search text must have at least 2 characters.");
      } else {
         return BuildersKt.withContext(
            (CoroutineContext)Dispatchers.getIO(),
            (Function2)(new LxSuspendLambda2(null) {
               int label;
               // $VF: synthetic field
               private Object L$0;

               public final Object invokeSuspend(Object $result) {
                  CoroutineScope $this$withContext = (CoroutineScope)this.L$0;
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        PackageManager pm = ctx.getPackageManager();
                        List var10000 = pm.getInstalledApplications(0);
                        Intrinsics.checkNotNullExpressionValue(var10000, "getInstalledApplications(...)");
                        Iterable $this$map_1 = var10000;
                        int $i$f$map_1_314 = 0;
                        var destination_2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_1, 10));
                        int $i$f$mapTo_2_548 = 0;

                        for (Object item_2 : $this$map_1) {
                           ApplicationInfo var12 = (ApplicationInfo)item_2;
                           int $i$a$_map_AssistantCore$findApps$2$apps$1_3_550_0 = 0;
                           String var15 = var12.packageName;

                           Object var16;
                           try {
                              int $i$a$_runCatching_AssistantCore$findApps$2$apps$1$1_4_315_3 = 0;
                              var16 = KotlinResult.ok(pm.getApplicationLabel(var12).toString());
                           } catch (Throwable var20) {
                              var16 = KotlinResult.ok(ResultKt.createFailure(var20));
                           }

                           String var10001 = (String)(KotlinResult.isFailure(var16) ? null : var16);
                           if (var10001 == null) {
                              var10001 = var12.packageName;
                           }

                           destination_2.add(TuplesKt.to(var15, var10001));
                        }

                        List apps = (List)destination_2;
                        $this$map_1 = AssistantLogic.rankApps$default(AssistantLogic.INSTANCE, apps, q, 0, 4, null);
                        $i$f$map_1_314 = 0;
                        destination_2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_1, 10));
                        $i$f$mapTo_2_548 = 0;

                        for (Object item_6 : $this$map_1) {
                           Pair var27 = (Pair)item_6;
                           int $i$a$_map_AssistantCore$findApps$2$1_7_555_0 = 0;
                           String pkg_7 = (String)var27.component1();
                           String label_7 = (String)var27.component2();
                           Pair[] var30 = new Pair[]{TuplesKt.to("package", pkg_7), TuplesKt.to("label", label_7)};
                           destination_2.add(MapsKt.mapOf(var30));
                        }

                        return (List)destination_2;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                  this.L$0 = value;
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super List<? extends Map<String, String>>> p2) {
                  this.L$0 = p1;
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            }),
            $completion
         );
      }
   }

   @Nullable
   public final Object appRoute(
      @NotNull Context ctx,
      @NotNull final String indexJson,
      @NotNull final String appPackage,
      @NotNull Continuation<? super Map<String, ? extends Object>> $completion
   ) {
      return BuildersKt.withContext(
         (CoroutineContext)Dispatchers.getIO(),
         (Function2)(
            new LxSuspendLambda2(null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        String pkg = StringsKt.trim(appPackage).toString();
                        if (pkg.length() == 0) {
                           throw new AssistantError("invalid_argument", "The app package is empty.");
                        }

                        ParsedIndex index = AssistantCore.INSTANCE.requireIndex(indexJson);
                        AppRouteResult r = AssistantLogic.INSTANCE.appRoute(index, pkg);
                        Pair[] var5 = new Pair[]{
                           TuplesKt.to("app", AssistantLogic.INSTANCE.clean(pkg, 200)),
                           TuplesKt.to("target", AssistantLogic.clean$default(AssistantLogic.INSTANCE, r.getTarget(), 0, 2, null)),
                           TuplesKt.to("target_name", r.getTargetName()),
                           TuplesKt.to("rule_name", r.getRuleName()),
                           TuplesKt.to("conditional", Boxing.boxBoolean(r.getConditional()))
                        };
                        return MapsKt.mapOf(var5);
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, ? extends Object>> p2) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            }
         ),
         $completion
      );
   }

   @Nullable
   public final Object checkUrl(
      @NotNull Context param1, @NotNull String param2, @Nullable String param3, @NotNull Continuation<? super Map<String, ? extends Object>> param4
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1064)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:565)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 000: aload 4
      // 002: instanceof com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1
      // 005: ifeq 02b
      // 008: aload 4
      // 00a: checkcast com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1
      // 00d: astore 10
      // 00f: aload 10
      // 011: getfield com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.label I
      // 014: ldc_w -2147483648
      // 017: iand
      // 018: ifeq 02b
      // 01b: aload 10
      // 01d: dup
      // 01e: getfield com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.label I
      // 021: ldc_w -2147483648
      // 024: isub
      // 025: putfield com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.label I
      // 028: goto 037
      // 02b: new com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1
      // 02e: dup
      // 02f: aload 0
      // 030: aload 4
      // 032: invokespecial com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.<init> (Lcom/leadaxe/lxbox/appfunctions/AssistantCore;Lkotlin/coroutines/Continuation;)V
      // 035: astore 10
      // 037: aload 10
      // 039: getfield com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.result Ljava/lang/Object;
      // 03c: astore 9
      // 03e: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 041: astore 11
      // 043: aload 10
      // 045: getfield com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.label I
      // 048: tableswitch 281 0 1 24 202
      // 060: aload 9
      // 062: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 065: getstatic com/leadaxe/lxbox/appfunctions/AssistantLogic.INSTANCE Lcom/leadaxe/lxbox/appfunctions/AssistantLogic;
      // 068: aload 2
      // 069: invokevirtual com/leadaxe/lxbox/appfunctions/AssistantLogic.normalizeUrl (Ljava/lang/String;)Ljava/lang/String;
      // 06c: dup
      // 06d: ifnonnull 07e
      // 070: pop
      // 071: new com/leadaxe/lxbox/appfunctions/AssistantError
      // 074: dup
      // 075: ldc "invalid_argument"
      // 077: ldc_w "The address must be an http or https URL."
      // 07a: invokespecial com/leadaxe/lxbox/appfunctions/AssistantError.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 07d: athrow
      // 07e: astore 5
      // 080: aload 0
      // 081: invokespecial com/leadaxe/lxbox/appfunctions/AssistantCore.tunnelUp ()Z
      // 084: ifne 099
      // 087: aload 0
      // 088: ldc "vpn_off"
      // 08a: aconst_null
      // 08b: aconst_null
      // 08c: bipush 0
      // 08d: bipush 0
      // 08e: aconst_null
      // 08f: aconst_null
      // 090: aconst_null
      // 091: sipush 254
      // 094: aconst_null
      // 095: invokestatic com/leadaxe/lxbox/appfunctions/AssistantCore.urlReport$default (Lcom/leadaxe/lxbox/appfunctions/AssistantCore;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/leadaxe/lxbox/appfunctions/RouteSummary;Ljava/util/List;Ljava/lang/String;ILjava/lang/Object;)Ljava/util/Map;
      // 098: areturn
      // 099: aload 0
      // 09a: invokespecial com/leadaxe/lxbox/appfunctions/AssistantCore.requireCore ()Lcom/leadaxe/lxbox/vpn/ServiceCommandClient;
      // 09d: astore 6
      // 09f: getstatic com/leadaxe/lxbox/appfunctions/AssistantCore.checkRunning Ljava/util/concurrent/atomic/AtomicBoolean;
      // 0a2: bipush 0
      // 0a3: bipush 1
      // 0a4: invokevirtual java/util/concurrent/atomic/AtomicBoolean.compareAndSet (ZZ)Z
      // 0a7: ifne 0bd
      // 0aa: aload 0
      // 0ab: ldc_w "busy"
      // 0ae: aconst_null
      // 0af: aconst_null
      // 0b0: bipush 0
      // 0b1: bipush 0
      // 0b2: aconst_null
      // 0b3: aconst_null
      // 0b4: aconst_null
      // 0b5: sipush 254
      // 0b8: aconst_null
      // 0b9: invokestatic com/leadaxe/lxbox/appfunctions/AssistantCore.urlReport$default (Lcom/leadaxe/lxbox/appfunctions/AssistantCore;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/leadaxe/lxbox/appfunctions/RouteSummary;Ljava/util/List;Ljava/lang/String;ILjava/lang/Object;)Ljava/util/Map;
      // 0bc: areturn
      // 0bd: nop
      // 0be: invokestatic kotlinx/coroutines/Dispatchers.getIO ()Lkotlinx/coroutines/CoroutineDispatcher;
      // 0c1: checkcast kotlin/coroutines/CoroutineContext
      // 0c4: aload 6
      // 0c6: aload 5
      // 0c8: aload 3
      // 0c9: aload 1
      // 0ca: invokedynamic invoke (Lcom/leadaxe/lxbox/vpn/ServiceCommandClient;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)Lkotlin/jvm/functions/Function0; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/leadaxe/lxbox/appfunctions/AssistantCore.checkUrl$lambda$0 (Lcom/leadaxe/lxbox/vpn/ServiceCommandClient;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)Ljava/util/Map;, ()Ljava/util/Map; ]
      // 0cf: aload 10
      // 0d1: aload 10
      // 0d3: aload 1
      // 0d4: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 0d7: putfield com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.L$0 Ljava/lang/Object;
      // 0da: aload 10
      // 0dc: aload 2
      // 0dd: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 0e0: putfield com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.L$1 Ljava/lang/Object;
      // 0e3: aload 10
      // 0e5: aload 3
      // 0e6: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 0e9: putfield com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.L$2 Ljava/lang/Object;
      // 0ec: aload 10
      // 0ee: aload 5
      // 0f0: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 0f3: putfield com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.L$3 Ljava/lang/Object;
      // 0f6: aload 10
      // 0f8: aload 6
      // 0fa: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 0fd: putfield com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.L$4 Ljava/lang/Object;
      // 100: aload 10
      // 102: bipush 1
      // 103: putfield com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.label I
      // 106: invokestatic kotlinx/coroutines/InterruptibleKt.runInterruptible (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 109: dup
      // 10a: aload 11
      // 10c: if_acmpne 149
      // 10f: aload 11
      // 111: areturn
      // 112: aload 10
      // 114: getfield com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.L$4 Ljava/lang/Object;
      // 117: checkcast com/leadaxe/lxbox/vpn/ServiceCommandClient
      // 11a: astore 6
      // 11c: aload 10
      // 11e: getfield com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.L$3 Ljava/lang/Object;
      // 121: checkcast java/lang/String
      // 124: astore 5
      // 126: aload 10
      // 128: getfield com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.L$2 Ljava/lang/Object;
      // 12b: checkcast java/lang/String
      // 12e: astore 3
      // 12f: aload 10
      // 131: getfield com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.L$1 Ljava/lang/Object;
      // 134: checkcast java/lang/String
      // 137: astore 2
      // 138: aload 10
      // 13a: getfield com/leadaxe/lxbox/appfunctions/AssistantCore$checkUrl$1.L$0 Ljava/lang/Object;
      // 13d: checkcast android/content/Context
      // 140: astore 1
      // 141: nop
      // 142: aload 9
      // 144: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 147: aload 9
      // 149: astore 7
      // 14b: getstatic com/leadaxe/lxbox/appfunctions/AssistantCore.checkRunning Ljava/util/concurrent/atomic/AtomicBoolean;
      // 14e: bipush 0
      // 14f: invokevirtual java/util/concurrent/atomic/AtomicBoolean.set (Z)V
      // 152: aload 7
      // 154: areturn
      // 155: astore 8
      // 157: getstatic com/leadaxe/lxbox/appfunctions/AssistantCore.checkRunning Ljava/util/concurrent/atomic/AtomicBoolean;
      // 15a: bipush 0
      // 15b: invokevirtual java/util/concurrent/atomic/AtomicBoolean.set (Z)V
      // 15e: aload 8
      // 160: athrow
      // 161: new java/lang/IllegalStateException
      // 164: dup
      // 165: ldc_w "call to 'resume' before 'invoke' with coroutine"
      // 168: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 16b: athrow
   }

   private final Map<String, Object> runUrlCheck(ServiceCommandClient cc, String link, String pkg, String inbound) {
      CommandClient var10000 = cc.newCallClient();
      if (var10000 == null) {
         throw new AssistantError("core_error", "The VPN core is not reachable yet. Try again in a few seconds.");
      } else {
         CommandClient client = var10000;
         AssistantCore.UrlCheckCollector collector = new AssistantCore.UrlCheckCollector();
         ConnectionTestSession session = null;

         Map var30;
         try {
            ConnectionTestRequest t = Libbox.newConnectionTestRequest();
            int $i$a$_apply_AssistantCore$runUrlCheck$request$1_1_369_0 = 0;
            t.setLink(link);
            t.setPackageName(ConnTestInbound.INSTANCE.packageFor(pkg));
            t.setInbound(inbound);
            t.setAppDNS(true);
            t.setDepth(0);
            t.setFresh(true);
            session = client.startConnectionTest(t, collector);
            boolean finished = collector.getDone().await(20000L, TimeUnit.MILLISECONDS);
            var30 = collector.report(finished);
         } catch (AssistantError var25) {
            throw var25;
         } catch (InterruptedException var26) {
            throw var26;
         } catch (Exception var27) {
            Log.w("AssistantCore", "checkUrl failed: " + var27.getClass().getSimpleName());
            if (AssistantLogic.INSTANCE.isCoreTransportError(var27.getMessage())) {
               throw new AssistantError("core_error", "The VPN core is not reachable yet. Try again in a few seconds.");
            }

            AssistantError var35;
            AssistantLogic var10003 = AssistantLogic.INSTANCE;
            String var10004 = var27.getMessage();
            if (var10004 == null) {
               var10004 = "Connection test failed.";
            }

            var35 = new AssistantError("core_error", var10003.cleanError(var10004));
            throw var35;
         } finally {
            if (session != null) {
               ConnectionTestSession var11 = session;

               Object var12;
               try {
                  int $i$a$_runCatching_AssistantCore$runUrlCheck$1_12_393_0 = 0;
                  var11.cancel();
                  var12 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var24) {
                  var12 = KotlinResult.ok(ResultKt.createFailure(var24));
               }

               KotlinResult.box(var12);
            }

            CommandClient var10 = client;

            try {
               int $i$a$_runCatching_AssistantCore$runUrlCheck$2_13_394_0 = 0;
               var10.disconnect();
               Object var32 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var23) {
               Object var31 = KotlinResult.ok(ResultKt.createFailure(var23));
            }
         }

         return var30;
      }
   }

   private final Map<String, Object> urlReport(
      String outcome, String failedStage, String error, int httpStatus, int elapsedMs, RouteSummary route, List<String> findings, String dnsServer
   ) {
      Pair[] var9 = new Pair[8];
      var9[0] = TuplesKt.to("outcome", outcome);
      var9[1] = TuplesKt.to("failed_stage", failedStage);
      var9[2] = TuplesKt.to("error", error);
      var9[3] = TuplesKt.to("http_status", httpStatus);
      var9[4] = TuplesKt.to("elapsed_ms", elapsedMs);
      Pair[] var10 = new Pair[]{
         TuplesKt.to("direction", route.getDirection()),
         TuplesKt.to("exit", route.getExit()),
         TuplesKt.to("direct", route.getDirect()),
         TuplesKt.to("blocked", route.getBlocked())
      };
      var9[5] = TuplesKt.to("route", MapsKt.mapOf(var10));
      var9[6] = TuplesKt.to("findings", findings);
      var9[7] = TuplesKt.to(
         "advice", AssistantLogic.INSTANCE.advice(outcome, failedStage, findings, httpStatus, route.getDirect(), route.getBlocked(), dnsServer)
      );
      return MapsKt.mapOf(var9);
   }

   // $VF: synthetic method
   static Map urlReport$default(
      AssistantCore var0, String var1, String var2, String var3, int var4, int var5, RouteSummary var6, List var7, String var8, int var9, Object var10
   ) {
      if ((var9 & 2) != 0) {
         var2 = "";
      }

      if ((var9 & 4) != 0) {
         var3 = "";
      }

      if ((var9 & 8) != 0) {
         var4 = 0;
      }

      if ((var9 & 16) != 0) {
         var5 = 0;
      }

      if ((var9 & 32) != 0) {
         var6 = new RouteSummary("", "", false, false);
      }

      if ((var9 & 64) != 0) {
         var7 = CollectionsKt.emptyList();
      }

      if ((var9 & 128) != 0) {
         var8 = "";
      }

      return var0.urlReport(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static final Map checkUrl$lambda$0(ServiceCommandClient $cc, String $link, String $appPackage, Context $ctx) {
      String var10003 = $appPackage != null ? StringsKt.trim($appPackage).toString() : null;
      if (var10003 == null) {
         var10003 = "";
      }

      return INSTANCE.runUrlCheck($cc, $link, var10003, ConnTestInbound.INSTANCE.current($ctx));
   }

      @SourceDebugExtension({"SMAP\nAssistantCore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssistantCore.kt\ncom/leadaxe/lxbox/appfunctions/AssistantCore$LiveGroup\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,547:1\n1642#2,10:548\n1915#2:558\n1916#2:560\n1652#2:561\n1#3:559\n*S KotlinDebug\n*F\n+ 1 AssistantCore.kt\ncom/leadaxe/lxbox/appfunctions/AssistantCore$LiveGroup\n*L\n90#1:548,10\n90#1:558\n90#1:560\n90#1:561\n90#1:559\n*E\n"})
   private static final class LiveGroup {
      @NotNull
      private final String tag;
      @NotNull
      private final String selected;
      private final boolean selectable;
      @NotNull
      private final Lazy members$delegate;

      public LiveGroup(@NotNull String tag, @NotNull String selected, @NotNull List<String> partial, boolean complete, boolean selectable) {

super();
         Intrinsics.checkNotNullParameter(tag, "tag");
         Intrinsics.checkNotNullParameter(selected, "selected");
         Intrinsics.checkNotNullParameter(partial, "partial");

         this.tag = tag;
         this.selected = selected;
         this.selectable = selectable;
         this.members$delegate = LazyKt.lazy((p0, p1, p2) -> AssistantCore.LiveGroup.members_delegate$lambda$0(p0, p1, p2));
      }

      @NotNull
      public final String getTag() {
         return this.tag;
      }

      @NotNull
      public final String getSelected() {
         return this.selected;
      }

      public final boolean getSelectable() {
         return this.selectable;
      }

      @NotNull
      public final List<String> getMembers() {
         Lazy var1 = this.members$delegate;
         return (List<String>)var1.getValue();
      }

      private static final List members_delegate$lambda$0(boolean $complete, List $partial, AssistantCore.LiveGroup this$0) {
         if ($complete) {
            return $partial;
         } else {
            ServiceCommandClient var23;
            label48: {
               var23 = CoreSession.INSTANCE.getClient();
               if (var23 != null) {
                  Map var22 = var23.group(this$0.tag);
                  if (var22 != null) {
                     var23 = (ServiceCommandClient)var22.get("items");
                     break label48;
                  }
               }

               var23 = null;
            }

            Object var5 = var23;
            List var4 = var5 instanceof List ? (List)var5 : null;
            List var25;
            if (var4 != null) {
               var5 = var4;
               int $i$f$mapNotNull_1_90 = 0;
               var destination_2 = new ArrayList();
               int $i$f$mapNotNullTo_2_548 = 0;
               int $i$f$forEach_3_557 = 0;

               for (Object element_3 : var5) {
                  int $i$a$_forEach_CollectionsKt___CollectionsKt$mapNotNullTo$1_4_558_2 = 0;
                  Map it_6 = (Map)element_3;
                  int $i$a$_mapNotNull_AssistantCore$LiveGroup$members$2$full$1_6_557_0 = 0;
                  Object var18 = it_6.get("tag");
                  String var24 = var18 instanceof String ? (String)var18 : null;
                  if ((var18 instanceof String ? (String)var18 : null) != null) {
                     Object it_4 = var24;
                     int $i$a$_let_CollectionsKt___CollectionsKt$mapNotNullTo$1$1_5_559_4 = 0;
                     destination_2.add(it_4);
                  }
               }

               var25 = (List)destination_2;
            } else {
               var25 = null;
            }

            List full = var25;
            List var26 = full;
            if (full == null) {
               var26 = $partial;
            }

            return var26;
         }
      }
   }

      private static final class Outcome {
      @NotNull
      private final String error;
      private final int rootCause;
      private final int httpStatus;
      private final int elapsedMs;
      @NotNull
      private final List<String> findings;

      public Outcome(@NotNull String error, int rootCause, int httpStatus, int elapsedMs, @NotNull List<String> findings) {

super();
         Intrinsics.checkNotNullParameter(error, "error");
         Intrinsics.checkNotNullParameter(findings, "findings");

         this.error = error;
         this.rootCause = rootCause;
         this.httpStatus = httpStatus;
         this.elapsedMs = elapsedMs;
         this.findings = findings;
      }

      @NotNull
      public final String getError() {
         return this.error;
      }

      public final int getRootCause() {
         return this.rootCause;
      }

      public final int getHttpStatus() {
         return this.httpStatus;
      }

      public final int getElapsedMs() {
         return this.elapsedMs;
      }

      @NotNull
      public final List<String> getFindings() {
         return this.findings;
      }
   }

      @SourceDebugExtension({"SMAP\nAssistantCore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssistantCore.kt\ncom/leadaxe/lxbox/appfunctions/AssistantCore$UrlCheckCollector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,547:1\n1#2:548\n1#2:560\n1642#3,10:549\n1915#3:559\n1916#3:561\n1652#3:562\n*S KotlinDebug\n*F\n+ 1 AssistantCore.kt\ncom/leadaxe/lxbox/appfunctions/AssistantCore$UrlCheckCollector\n*L\n493#1:560\n493#1:549,10\n493#1:559\n493#1:561\n493#1:562\n*E\n"})
   private static final class UrlCheckCollector implements ConnectionTestHandler {
      @NotNull
      private final CountDownLatch done = new CountDownLatch(1);
      @NotNull
      private final ConcurrentHashMap<Integer, TraceStage> stages = new ConcurrentHashMap<>();
      @NotNull
      private final ConcurrentLinkedQueue<Integer> order = new ConcurrentLinkedQueue<>();
      @NotNull
      private final AtomicReference<AssistantCore.Outcome> outcome = new AtomicReference<>(null);
      @NotNull
      private final AtomicReference<String> streamError = new AtomicReference<>(null);

      public UrlCheckCollector() {
      }

      @NotNull
      public final CountDownLatch getDone() {
         return this.done;
      }

      public void onStage(@Nullable ConnectionTestStage stage) {
         AssistantCore.UrlCheckCollector var2 = this;

         try {
            UrlCheckCollector $this$onStage_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_AssistantCore$UrlCheckCollector$onStage$1_1_443_0 = 0;
            if (stage != null) {
               TraceStage var10000;
               int var10002 = stage.id();
               int var10003 = stage.parent();
               String var10004 = stage.kind();
               if (var10004 == null) {
                  var10004 = "";
               }

               String var10005 = stage.subject();
               if (var10005 == null) {
                  var10005 = "";
               }

               int var10006 = stage.result();
               String var10007 = stage.errorMessage();
               if (var10007 == null) {
                  var10007 = "";
               }

               var10000 = new TraceStage(
                  var10002, var10003, var10004, var10005, var10006, var10007, $this$onStage_u24lambda_u240_1.attrs(stage.attrs())
               );
               TraceStage s_1 = var10000;
               if ($this$onStage_u24lambda_u240_1.stages.put(s_1.getId(), s_1) == null) {
                  $this$onStage_u24lambda_u240_1.order.add(s_1.getId());
               }
            }

            $this$onStage_u24lambda_u240_1 = (AssistantCore.UrlCheckCollector)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var6));
         }
      }

      public void onResult(@Nullable ConnectionTestResult result) {
         AssistantCore.UrlCheckCollector var2 = this;

         try {
            UrlCheckCollector $this$onResult_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_AssistantCore$UrlCheckCollector$onResult$1_1_459_0 = 0;
            if (result != null) {
               ArrayList codes_1 = new ArrayList();
               ConnectionTestFindingIterator it_1 = result.findings();

               while (it_1 != null && it_1.hasNext()) {
                  ConnectionTestFinding var10000 = it_1.next();
                  if (var10000 != null) {
                     String var11 = var10000.code();
                     if (var11 != null) {
                        String code_1 = var11;
                        if (code_1.length() > 0 && !codes_1.contains(code_1)) {
                           codes_1.add(AssistantLogic.clean$default(AssistantLogic.INSTANCE, code_1, 0, 2, null));
                        }
                     }
                  }
               }

               AtomicReference var12 = $this$onResult_u24lambda_u240_1.outcome;
               AssistantCore.Outcome var10002;
               String var10004 = result.errorMessage();
               if (var10004 == null) {
                  var10004 = "";
               }

               var10002 = new AssistantCore.Outcome(var10004, result.rootCause(), result.httpStatus(), result.elapsedMs(), codes_1);
               var12.compareAndSet(null, var10002);
            }

            Object var10 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var8) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var8));
         }

         this.done.countDown();
      }

      public void onError(@Nullable String message) {
         AssistantCore.UrlCheckCollector var2 = this;

         try {
            UrlCheckCollector $this$onError_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_AssistantCore$UrlCheckCollector$onError$1_1_479_0 = 0;
            String var10002 = message;
            if (message == null) {
               var10002 = "failed";
            }

            $this$onError_u24lambda_u240_1 = (AssistantCore.UrlCheckCollector)KotlinResult.ok(
               $this$onError_u24lambda_u240_1.streamError.compareAndSet(null, var10002)
            );
         } catch (Throwable var5) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
         }

         this.done.countDown();
      }

      private final List<Pair<String, String>> attrs(ConnectionTestAttrIterator iter) {
         ArrayList out = new ArrayList();

         while (iter != null && iter.hasNext()) {
            ConnectionTestAttr var10000 = iter.next();
            if (var10000 != null) {
               ConnectionTestAttr a = var10000;
               String var10001 = a.key();
               if (var10001 == null) {
                  var10001 = "";
               }

               String var10002 = a.value();
               if (var10002 == null) {
                  var10002 = "";
               }

               out.add(TuplesKt.to(var10001, var10002));
            }
         }

         return out;
      }

      @NotNull
      public final Map<String, Object> report(boolean finished) {
         Iterable $this$mapNotNull_1 = this.order;
         int $i$f$mapNotNull_1_493 = 0;
         var destination_2 = new ArrayList();
         int $i$f$mapNotNullTo_2_549 = 0;
         int $i$f$forEach_3_558 = 0;

         for (Object element_3 : $this$mapNotNull_1) {
            int $i$a$_forEach_CollectionsKt___CollectionsKt$mapNotNullTo$1_4_559_2 = 0;
            Integer it_6 = (Integer)element_3;
            int $i$a$_mapNotNull_AssistantCore$UrlCheckCollector$report$list$1_6_558_0 = 0;
            TraceStage var10000 = this.stages.get(it_6);
            if (var10000 != null) {
               Object it_4 = var10000;
               int $i$a$_let_CollectionsKt___CollectionsKt$mapNotNullTo$1$1_5_560_4 = 0;
               destination_2.add(it_4);
            }
         }

         List list = (List)destination_2;
         RouteSummary route = AssistantLogic.INSTANCE.routeFromStages(list);
         AssistantCore.Outcome o = this.outcome.get();
         if (o == null) {
            String err = this.streamError.get();
            if (finished && AssistantLogic.INSTANCE.isCoreTransportError(err)) {
               throw new AssistantError("core_error", "The VPN core is not reachable yet. Try again in a few seconds.");
            } else {
               return finished && err != null
                  ? urlReport$default(this, "failed", null, AssistantLogic.INSTANCE.cleanError(err), 0, 0, route, null, null, 218, null)
                  : urlReport$default(this, "timeout", null, null, 0, 0, route, null, null, 222, null);
            }
         } else if (Intrinsics.areEqual(o.getError(), "busy")) {
            return urlReport$default(this, "busy", null, null, 0, 0, null, null, null, 254, null);
         } else if (o.getError().length() > 0) {
            return urlReport$default(
               this, "failed", null, AssistantLogic.INSTANCE.cleanError(o.getError()), 0, o.getElapsedMs(), route, o.getFindings(), null, 138, null
            );
         } else if (o.getRootCause() != 0) {
            TraceStage root = this.stages.get(o.getRootCause());
            AssistantLogic.FailedStage failed = AssistantLogic.INSTANCE.failedStage(this.stages, o.getRootCause());
            String var22 = failed.getStageClass();
            String var8 = failed.getDnsServer();
            String var23 = AssistantLogic.INSTANCE.cleanError(root != null ? root.getError() : null);
            int var24 = o.getHttpStatus();
            int var25 = o.getElapsedMs();
            List var12 = o.getFindings();
            return this.urlReport("failed", var22, var23, var24, var25, route, var12, var8);
         } else {
            return urlReport$default(this, "ok", null, null, o.getHttpStatus(), o.getElapsedMs(), route, o.getFindings(), null, 134, null);
         }
      }

      private final Map<String, Object> urlReport(
         String outcome, String failedStage, String error, int httpStatus, int elapsedMs, RouteSummary route, List<String> findings, String dnsServer
      ) {
         return AssistantCore.INSTANCE.urlReport(outcome, failedStage, error, httpStatus, elapsedMs, route, findings, dnsServer);
      }

      // $VF: synthetic method
      static Map urlReport$default(
         AssistantCore.UrlCheckCollector var0,
         String var1,
         String var2,
         String var3,
         int var4,
         int var5,
         RouteSummary var6,
         List var7,
         String var8,
         int var9,
         Object var10
      ) {
         if ((var9 & 2) != 0) {
            var2 = "";
         }

         if ((var9 & 4) != 0) {
            var3 = "";
         }

         if ((var9 & 8) != 0) {
            var4 = 0;
         }

         if ((var9 & 16) != 0) {
            var5 = 0;
         }

         if ((var9 & 32) != 0) {
            var6 = new RouteSummary("", "", false, false);
         }

         if ((var9 & 64) != 0) {
            var7 = CollectionsKt.emptyList();
         }

         if ((var9 & 128) != 0) {
            var8 = "";
         }

         return var0.urlReport(var1, var2, var3, var4, var5, var6, var7, var8);
      }
   }
}
