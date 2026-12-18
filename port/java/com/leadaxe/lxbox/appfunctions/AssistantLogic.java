package com.leadaxe.lxbox.appfunctions;

import com.leadaxe.lxbox.support.KotlinResult;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@SourceDebugExtension({"SMAP\nAssistantLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssistantLogic.kt\ncom/leadaxe/lxbox/appfunctions/AssistantLogic\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,545:1\n1#2:546\n1#2:558\n1#2:572\n1#2:590\n1#2:604\n1642#3,10:547\n1915#3:557\n1916#3:559\n1652#3:560\n1642#3,10:561\n1915#3:571\n1916#3:573\n1652#3:574\n1586#3:575\n1661#3,3:576\n1642#3,10:579\n1915#3:589\n1916#3:591\n1652#3:592\n1642#3,10:593\n1915#3:603\n1916#3:605\n1652#3:606\n777#3:607\n873#3,2:608\n1586#3:610\n1661#3,3:611\n296#3,2:614\n1807#3,3:616\n777#3:619\n873#3,2:620\n1586#3:622\n1661#3,3:623\n296#3,2:628\n296#3,2:630\n296#3,2:632\n296#3,2:634\n1807#3,3:636\n1342#4,2:626\n1107#5,2:639\n*S KotlinDebug\n*F\n+ 1 AssistantLogic.kt\ncom/leadaxe/lxbox/appfunctions/AssistantLogic\n*L\n158#1:558\n168#1:572\n197#1:590\n202#1:604\n158#1:547,10\n158#1:557\n158#1:559\n158#1:560\n168#1:561,10\n168#1:571\n168#1:573\n168#1:574\n178#1:575\n178#1:576,3\n197#1:579,10\n197#1:589\n197#1:591\n197#1:592\n202#1:593,10\n202#1:603\n202#1:605\n202#1:606\n214#1:607\n214#1:608,2\n215#1:610\n215#1:611,3\n236#1:614,2\n243#1:616,3\n262#1:619\n262#1:620,2\n270#1:622\n270#1:623,3\n346#1:628,2\n347#1:630,2\n360#1:632,2\n365#1:634,2\n403#1:636,3\n280#1:626,2\n436#1:639,2\n*E\n"})
public final class AssistantLogic {
   @NotNull
   public static final AssistantLogic INSTANCE = new AssistantLogic();
   public static final int NAME_MAX = 64;
   public static final int ERROR_MAX = 200;
   public static final int EXITS_LIMIT = 200;
   public static final int APPS_LIMIT = 10;
   public static final int APP_QUERY_MIN = 2;
   @NotNull
   public static final String MSG_BAD_INDEX = "The index is empty or not valid JSON.";
   @NotNull
   public static final String MSG_VPN_OFF = "The VPN is off. Start it first.";
   @NotNull
   public static final String MSG_CORE_DOWN = "The VPN core is not reachable yet. Try again in a few seconds.";
   @NotNull
   public static final String TARGET_DIRECT = "direct";
   @NotNull
   public static final String TARGET_BLOCK = "block";
   @NotNull
   public static final String STAGE_DNS = "dns";
   @NotNull
   public static final String STAGE_ROUTE = "route";
   @NotNull
   public static final String STAGE_TUNNEL = "tunnel";
   @NotNull
   public static final String STAGE_CONNECT = "connect";
   @NotNull
   public static final String STAGE_TLS = "tls";
   @NotNull
   public static final String STAGE_HTTP = "http";
   @NotNull
   private static final Set<String> DNS_KINDS;
   @NotNull
   public static final String OUTCOME_OK = "ok";
   @NotNull
   public static final String OUTCOME_FAILED = "failed";
   @NotNull
   public static final String OUTCOME_VPN_OFF = "vpn_off";
   @NotNull
   public static final String OUTCOME_BUSY = "busy";
   @NotNull
   public static final String OUTCOME_TIMEOUT = "timeout";
   @NotNull
   public static final String CONN_UP = "up";
   @NotNull
   public static final String CONN_CONNECTING = "connecting";
   @NotNull
   public static final String CONN_IDLE = "idle";
   @NotNull
   public static final String CONN_NEEDS_LOGIN = "needs_login";
   @NotNull
   public static final String CONN_DOWN = "down";
   @NotNull
   public static final String CONN_DISABLED = "disabled";
   @NotNull
   public static final String CONN_UNKNOWN = "unknown";
   public static final long BRIDGE_WAIT_MS = 10000L;
   public static final long BRIDGE_POLL_MS = 200L;
   public static final long BRIDGE_CALL_TIMEOUT_MS = 30000L;
   @NotNull
   public static final String MSG_APP_NOT_OPEN = "L×Box is not open. Open the app and repeat.";
   @NotNull
   public static final String MSG_BRIDGE_TIMEOUT = "L×Box did not answer in time. Repeat the request.";
   @NotNull
   public static final String MSG_BRIDGE_BAD_REPLY = "L×Box returned an unexpected answer.";
   @NotNull
   private static final Set<String> API_METHODS;

   private AssistantLogic() {
   }

   @NotNull
   public final String clean(@Nullable String raw, int max) {
      CharSequence b = raw;
      if (b == null || b.length() == 0) {
         return "";
      } else {
         StringBuilder bx = new StringBuilder(raw.length());
         boolean lastSpace = false;
         String s = raw;
         int cut = 0;

         for (int var7 = raw.length(); cut < var7; cut++) {
            char ch = s.charAt(cut);
            int type = Character.getType(ch);
            boolean isBreak = ch == '\n' || ch == '\r' || ch == '\t' || ch == 8232 || ch == 8233 || ch == 133;
            if (!isBreak && ch != ' ' && ch != 160) {
               if (type != 15 && (8234 <= ch ? ch >= 8239 : true) && (8294 <= ch ? ch >= 8298 : true)) {
                  bx.append(ch);
                  lastSpace = false;
               }
            } else {
               if (!lastSpace && bx.length() > 0) {
                  bx.append(' ');
               }

               lastSpace = true;
            }
         }

         String var10000 = bx.toString();
         Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
         s = StringsKt.trimEnd(var10000).toString();
         if (s.length() > max) {
            cut = max;
            if (Character.isHighSurrogate(s.charAt(max - 1))) {
               cut = max - 1;
            }

            var10000 = s.substring(0, cut);
            Intrinsics.checkNotNullExpressionValue(var10000, "substring(...)");
            s = StringsKt.trimEnd(var10000).toString();
         }

         return s;
      }
   }

   // $VF: synthetic method
   public static String clean$default(AssistantLogic var0, String var1, int var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = 64;
      }

      return var0.clean(var1, var2);
   }

   @NotNull
   public final String cleanError(@Nullable String raw) {
      return this.clean(raw, 200);
   }

   public final boolean isCoreTransportError(@Nullable String raw) {
      return raw != null && StringsKt.contains(raw, "rpc error:", false);
   }

   @Nullable
   public final ParsedIndex parseIndex(@Nullable String json) {
      CharSequence root = json;
      if (root == null || StringsKt.isBlank(root)) {
         return null;
      } else {
         AssistantLogic connections = this;

         Object $this$parseIndex_u24lambda_u240_1;
         try {
            $this$parseIndex_u24lambda_u240_1 = connections;
            int $i$a$_runCatching_AssistantLogic$parseIndex$root$1_1_157_0 = 0;
            $this$parseIndex_u24lambda_u240_1 = (AssistantLogic)KotlinResult.ok(new JSONObject(json));
         } catch (Throwable var22) {
            $this$parseIndex_u24lambda_u240_1 = (AssistantLogic)KotlinResult.ok(ResultKt.createFailure(var22));
         }

         JSONObject var10000 = (JSONObject)(KotlinResult.isFailure($this$parseIndex_u24lambda_u240_1) ? null : $this$parseIndex_u24lambda_u240_1);
         if (var10000 == null) {
            return null;
         } else {
            JSONObject rootx = var10000;
            Iterable $this$mapNotNull_2 = this.objects(rootx.optJSONArray("directions"));
            int $i$f$mapNotNull_2_158 = 0;
            var destination_3 = new ArrayList();
            int $i$f$mapNotNullTo_3_547 = 0;
            int $i$f$forEach_4_556 = 0;

            for (Object element_4 : $this$mapNotNull_2) {
               int $i$a$_forEach_CollectionsKt___CollectionsKt$mapNotNullTo$1_5_557_3 = 0;
               JSONObject o_7 = (JSONObject)element_4;
               int $i$a$_mapNotNull_AssistantLogic$parseIndex$directions$1_7_556_0 = 0;
               String tag_7 = o_7.optString("tag");
               Intrinsics.checkNotNull(tag_7);
               IndexDirection var47;
               if (tag_7.length() == 0) {
                  var47 = null;
               } else {
                  String var10003 = o_7.optString("name");
                  Intrinsics.checkNotNullExpressionValue(var10003, "optString(...)");
                  var47 = new IndexDirection(tag_7, var10003, o_7.optBoolean("enabled", true), INSTANCE.strings(o_7.optJSONArray("exits")));
               }

               if (var47 != null) {
                  Object it_5 = var47;
                  int $i$a$_let_CollectionsKt___CollectionsKt$mapNotNullTo$1$1_6_558_5 = 0;
                  destination_3.add(it_5);
               }
            }

            List directions = (List)destination_3;
            $this$parseIndex_u24lambda_u240_1 = (Iterable)this.objects(rootx.optJSONArray("connections"));
            int $i$f$mapNotNull_8_168 = 0;
            var destination_9 = new ArrayList();
            int $i$f$mapNotNullTo_9_561 = 0;
            int $i$f$forEach_10_570 = 0;

            for (Object element_10 : $this$parseIndex_u24lambda_u240_1) {
               int $i$a$_forEach_CollectionsKt___CollectionsKt$mapNotNullTo$1_11_571_9 = 0;
               JSONObject o_13 = (JSONObject)element_10;
               int $i$a$_mapNotNull_AssistantLogic$parseIndex$connections$1_13_570_0 = 0;
               String id_13 = o_13.optString("id");
               Intrinsics.checkNotNull(id_13);
               IndexConnection var48;
               if (id_13.length() == 0) {
                  var48 = null;
               } else {
                  String var50 = o_13.optString("name");
                  Intrinsics.checkNotNullExpressionValue(var50, "optString(...)");
                  String var10004 = o_13.optString("type");
                  Intrinsics.checkNotNullExpressionValue(var10004, "optString(...)");
                  var48 = new IndexConnection(id_13, var50, var10004, o_13.optBoolean("enabled", true));
               }

               if (var48 != null) {
                  Object it_11 = var48;
                  int $i$a$_let_CollectionsKt___CollectionsKt$mapNotNullTo$1$1_12_572_11 = 0;
                  destination_9.add(it_11);
               }
            }

            List connectionsx = (List)destination_9;
            Iterable $this$map_14 = this.objects(rootx.optJSONArray("app_rules"));
            int $i$f$map_14_178 = 0;
            var destination_15 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_14, 10));
            $i$f$forEach_4_556 = 0;

            for (Object item_15 : $this$map_14) {
               JSONObject var40 = (JSONObject)item_15;
               int $i$a$_map_AssistantLogic$parseIndex$rules$1_16_577_0 = 0;
               String var10002 = var40.optString("name");
               Intrinsics.checkNotNullExpressionValue(var10002, "optString(...)");
               List var51 = INSTANCE.strings(var40.optJSONArray("packages"));
               List var52 = INSTANCE.strings(var40.optJSONArray("package_regexes"));
               String var10005 = var40.optString("outbound");
               Intrinsics.checkNotNullExpressionValue(var10005, "optString(...)");
               destination_15.add(new IndexAppRule(var10002, var51, var52, var10005, var40.optBoolean("conditional", false)));
            }

            $this$parseIndex_u24lambda_u240_1 = (List)destination_15;
            String var49 = rootx.optString("route_final");
            Intrinsics.checkNotNullExpressionValue(var49, "optString(...)");
            return new ParsedIndex(var49, directions, connectionsx, $this$parseIndex_u24lambda_u240_1);
         }
      }
   }

   private final List<JSONObject> objects(JSONArray arr) {
      if (arr == null) {
         return CollectionsKt.emptyList();
      } else {
         Iterable $this$mapNotNull_1 = (Iterable)RangesKt.until(0, arr.length());
         int $i$f$mapNotNull_1_197 = 0;
         var destination_2 = new ArrayList();
         int $i$f$mapNotNullTo_2_579 = 0;
         int $i$f$forEach_3_588 = 0;
         Iterator var9 = $this$mapNotNull_1.iterator();

         while (var9.hasNext()) {
            int element_3 = ((IntIterator)var9).nextInt();
            int $i$a$_forEach_CollectionsKt___CollectionsKt$mapNotNullTo$1_4_589_2 = 0;
            int $i$a$_mapNotNull_AssistantLogic$objects$1_6_588_0 = 0;
            JSONObject var10000 = arr.optJSONObject(element_3);
            if (var10000 != null) {
               Object it_4 = var10000;
               int $i$a$_let_CollectionsKt___CollectionsKt$mapNotNullTo$1$1_5_590_4 = 0;
               destination_2.add(it_4);
            }
         }

         return (List<JSONObject>)destination_2;
      }
   }

   private final List<String> strings(JSONArray arr) {
      if (arr == null) {
         return CollectionsKt.emptyList();
      } else {
         Iterable $this$mapNotNull_1 = (Iterable)RangesKt.until(0, arr.length());
         int $i$f$mapNotNull_1_202 = 0;
         var destination_2 = new ArrayList();
         int $i$f$mapNotNullTo_2_593 = 0;
         int $i$f$forEach_3_602 = 0;
         Iterator var9 = $this$mapNotNull_1.iterator();

         while (var9.hasNext()) {
            int element_3 = ((IntIterator)var9).nextInt();
            int $i$a$_forEach_CollectionsKt___CollectionsKt$mapNotNullTo$1_4_603_2 = 0;
            int $i$a$_mapNotNull_AssistantLogic$strings$1_6_602_0 = 0;
            String var10000;
            if (arr.isNull(element_3)) {
               var10000 = null;
            } else {
               String var15 = arr.optString(element_3);
               int $i$a$_takeIf_AssistantLogic$strings$1$1_7_203_6 = 0;
               Intrinsics.checkNotNull(var15);
               var10000 = var15.length() > 0 ? var15 : null;
            }

            if (var10000 != null) {
               Object it_4 = var10000;
               int $i$a$_let_CollectionsKt___CollectionsKt$mapNotNullTo$1$1_5_604_4 = 0;
               destination_2.add(it_4);
            }
         }

         return (List<String>)destination_2;
      }
   }

   @NotNull
   public final ExitFilterResult filterExits(@NotNull List<String> exits, @Nullable String query, int limit) {
      Intrinsics.checkNotNullParameter(exits, "exits");
      String var10000 = query != null ? StringsKt.trim(query).toString() : null;
      if (var10000 == null) {
         var10000 = "";
      }

      var10000 = var10000.toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
      String q = var10000;
      List var25;
      if (q.length() == 0) {
         var25 = exits;
      } else {
         Iterable $this$filter_1 = exits;
         int $i$f$filter_1_214 = 0;
         var destination_2 = new ArrayList();
         int $i$f$filterTo_2_607 = 0;

         for (Object element_2 : $this$filter_1) {
            String it_3 = (String)element_2;
            int $i$a$_filter_AssistantLogic$filterExits$matched$1_3_608_0 = 0;
            var10000 = it_3.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
            if (StringsKt.contains(var10000, q, false)) {
               destination_2.add(element_2);
            }
         }

         var25 = (List)destination_2;
      }

      List matched = var25;
      Iterable $this$map_4 = CollectionsKt.take(matched, limit);
      int $i$f$map_4_215 = 0;
      var destination_5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_4, 10));
      int $i$f$mapTo_5_610 = 0;

      for (Object item_5 : $this$map_4) {
         String var23 = (String)item_5;
         int $i$a$_map_AssistantLogic$filterExits$out$1_6_612_0 = 0;
         destination_5.add(clean$default(INSTANCE, var23, 0, 2, null));
      }

      List out = (List)destination_5;
      return new ExitFilterResult(out, matched.size(), matched.size() > limit);
   }

   // $VF: synthetic method
   public static ExitFilterResult filterExits$default(AssistantLogic var0, List var1, String var2, int var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = 200;
      }

      return var0.filterExits(var1, var2, var3);
   }

   @NotNull
   public final String normalizeTarget(@NotNull String outbound) {
      Intrinsics.checkNotNullParameter(outbound, "outbound");
      switch (outbound.hashCode()) {
         case -1331586071:
            if (outbound.equals("direct")) {
               return "direct";
            }
            break;
         case -934710369:
            if (outbound.equals("reject")) {
               return "block";
            }
            break;
         case 93832333:
            if (outbound.equals("block")) {
               return "block";
            }
            break;
         case 222667626:
            if (outbound.equals("direct-out")) {
               return "direct";
            }
      }

      return outbound;
   }

   @NotNull
   public final String targetName(@NotNull ParsedIndex index, @NotNull String target) {
      Object var14 = null;
      Object var15 = null;
      Intrinsics.checkNotNullParameter(index, "index");
      Intrinsics.checkNotNullParameter(target, "target");
      String var10000;
      if (Intrinsics.areEqual(target, "direct")) {
         var10000 = "Direct";
      } else if (Intrinsics.areEqual(target, "block")) {
         var10000 = "Block";
      } else {
         Iterable var4 = index.getDirections();
         int $i$f$firstOrNull_1_236 = 0;
         Iterator var6 = var4.iterator();

         while (true) {
            if (!var6.hasNext()) {
               var14 = null;
               break;
            }

            Object element_1 = var6.next();
            IndexDirection it_2 = (IndexDirection)element_1;
            int $i$a$_firstOrNull_AssistantLogic$targetName$1_2_614_0 = 0;
            if (Intrinsics.areEqual(it_2.getTag(), target)) {
               var14 = element_1;
               break;
            }
         }

         String var18;
         label33: {
            var15 = this;
            IndexDirection var16 = (IndexDirection)var14;
            if ((IndexDirection)var14 != null) {
               var18 = var16.getName();
               if (var18 != null) {
                  String var12 = var18;
                  int $i$a$_takeIf_AssistantLogic$targetName$2_3_236_0 = 0;
                  boolean var11 = var12.length() > 0;
                  var15 = this;
                  var18 = var11 ? var12 : null;
                  if ((var11 ? var12 : null) != null) {
                     break label33;
                  }
               }
            }

            var18 = target;
         }

         var10000 = clean$default((AssistantLogic)var15, var18, 0, 2, null);
      }

      return var10000;
   }

   @NotNull
   public final AppRouteResult appRoute(@NotNull ParsedIndex index, @NotNull String pkg) {
      Intrinsics.checkNotNullParameter(index, "index");
      Intrinsics.checkNotNullParameter(pkg, "pkg");

      for (IndexAppRule r : index.getAppRules()) {
         boolean var20;
         label52: {
            if (!r.getPackages().contains(pkg)) {
               var $this$any_1 = r.getPackageRegexes();
               int $i$f$any_1_243 = 0;
               if ($this$any_1 instanceof Collection && ((Collection)$this$any_1).isEmpty()) {
                  var20 = false;
               } else {
                  label61: {
                     for (Object element_1 : $this$any_1) {
                        String re_2 = (String)element_1;
                        int $i$a$_any_AssistantLogic$appRoute$hit$1_2_617_0 = 0;
                        AssistantLogic var12 = INSTANCE;

                        Object var13;
                        try {
                           int $i$a$_runCatching_AssistantLogic$appRoute$hit$1$1_3_244_2 = 0;
                           var13 = KotlinResult.ok(new Regex(re_2).containsMatchIn(pkg));
                        } catch (Throwable var15) {
                           var13 = KotlinResult.ok(ResultKt.createFailure(var15));
                        }

                        var13 = false;
                        if ((Boolean)(KotlinResult.isFailure(var13) ? var13 : var13)) {
                           var20 = true;
                           break label61;
                        }
                     }

                     var20 = false;
                  }
               }

               if (!var20) {
                  var20 = false;
                  break label52;
               }
            }

            var20 = true;
         }

         boolean hit = var20;
         if (hit) {
            String target = this.normalizeTarget(r.getOutbound());
            return new AppRouteResult(target, this.targetName(index, target), clean$default(this, r.getName(), 0, 2, null), r.getConditional());
         }
      }

      String target = this.normalizeTarget(index.getRouteFinal());
      return new AppRouteResult(target, this.targetName(index, target), "", false);
   }

   @NotNull
   public final List<Pair<String, String>> rankApps(@NotNull List<Pair<String, String>> apps, @NotNull String query, int limit) {
      Object var37 = null;
      Intrinsics.checkNotNullParameter(apps, "apps");
      Intrinsics.checkNotNullParameter(query, "query");
      String var10000 = StringsKt.trim(query).toString().toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
      String q = var10000;
      Iterable $this$filter_1 = apps;
      int $i$f$filter_1_262 = 0;
      var destination_2 = new ArrayList();
      int $i$f$filterTo_2_619 = 0;

      for (Object element_2 : $this$filter_1) {
         label36: {
            Pair var13 = (Pair)element_2;
            int $i$a$_filter_AssistantLogic$rankApps$matched$1_3_620_0 = 0;
            String pkg_3 = (String)var13.component1();
            String label_3 = (String)var13.component2();
            var10000 = label_3.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
            if (!StringsKt.contains(var10000, q, false)) {
               var10000 = pkg_3.toLowerCase(Locale.ROOT);
               Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
               if (!StringsKt.contains(var10000, q, false)) {
                  var37 = false;
                  break label36;
               }
            }

            var37 = true;
         }

         if ((Boolean)var37) {
            destination_2.add(element_2);
         }
      }

      List matched = (List)destination_2;
      Iterable var38 = matched;
      Comparator var25 = new AssistantLogic$rankApps$$inlined$compareBy$1(q);
      Comparator var26 = new AssistantLogic$rankApps$$inlined$thenBy$1(var25);
      List sorted = CollectionsKt.sortedWith(var38, new AssistantLogic$rankApps$$inlined$thenBy$2(var26));
      Iterable $this$map_4 = CollectionsKt.take(sorted, limit);
      int $i$f$map_4_270 = 0;
      var destination_5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_4, 10));
      int $i$f$mapTo_5_622 = 0;

      for (Object item_5 : $this$map_4) {
         Pair var32 = (Pair)item_5;
         int $i$a$_map_AssistantLogic$rankApps$1_6_624_0 = 0;
         String pkg_6 = (String)var32.component1();
         String label_6 = (String)var32.component2();
         var10000 = pkg_6;
         AssistantLogic var10001 = INSTANCE;
         CharSequence var18 = label_6;
         Object var10002;
         if (var18.length() == 0) {
            AssistantLogic var19 = var10001;
            int $i$a$_ifEmpty_AssistantLogic$rankApps$1$1_7_270_6 = 0;
            var10000 = pkg_6;
            var10001 = var19;
            var10002 = pkg_6;
         } else {
            var10002 = var18;
         }

         destination_5.add(TuplesKt.to(var10000, clean$default(var10001, (String)var10002, 0, 2, null)));
      }

      return (List<Pair<String, String>>)destination_5;
   }

   // $VF: synthetic method
   public static List rankApps$default(AssistantLogic var0, List var1, String var2, int var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = 10;
      }

      return var0.rankApps(var1, var2, var3);
   }

   @NotNull
   public final Pair<String, String> parseTrace(@Nullable String body) {
      Object ip = null;
      ip = "";
      Object loc = null;
      loc = "";
      String var10000 = body;
      if (body == null) {
         var10000 = "";
      }

      Sequence $this$forEach_1 = StringsKt.lineSequence(var10000);
      int $i$f$forEach_1_280 = 0;

      for (Object element_1 : $this$forEach_1) {
         String line_2 = (String)element_1;
         int $i$a$_forEach_AssistantLogic$parseTrace$1_2_626_0 = 0;
         String t_2 = StringsKt.trim(line_2).toString();
         if (StringsKt.startsWith(t_2, "ip=", false)) {
            AssistantLogic var13 = INSTANCE;
            String var10001 = t_2.substring(3);
            Intrinsics.checkNotNullExpressionValue(var10001, "substring(...)");
            ip = var13.clean(var10001, 64);
         } else if (StringsKt.startsWith(t_2, "loc=", false)) {
            AssistantLogic var14 = INSTANCE;
            String var16 = t_2.substring(4);
            Intrinsics.checkNotNullExpressionValue(var16, "substring(...)");
            var10000 = var14.clean(var16, 8).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "toUpperCase(...)");
            loc = var10000;
         }
      }

      return TuplesKt.to(ip, loc);
   }

   @NotNull
   public final AssistantLogic.FailedStage failedStage(@NotNull Map<Integer, TraceStage> stages, int rootId) {
      Intrinsics.checkNotNullParameter(stages, "stages");
      TraceStage var10000 = (TraceStage)stages.get(rootId);
      if (var10000 == null) {
         return new AssistantLogic.FailedStage("connect", "");
      } else {
         TraceStage root = var10000;
         TraceStage cur = root;

         for (int hops = 0; cur != null && hops++ < 64; cur = (TraceStage)stages.get(cur.getParent())) {
            if (DNS_KINDS.contains(cur.getKind())) {
               String server = Intrinsics.areEqual(cur.getKind(), "dns") ? cur.getSubject() : "";
               return new AssistantLogic.FailedStage("dns", server);
            }

            if (cur.getParent() == 0 || cur.getParent() == cur.getId()) {
               break;
            }
         }

         return new AssistantLogic.FailedStage(this.stageClass(root.getKind()), "");
      }
   }

   @NotNull
   public final String stageClass(@NotNull String kind) {
      Intrinsics.checkNotNullParameter(kind, "kind");
      switch (kind.hashCode()) {
         case -1987109506:
            if (kind.equals("proxy_header")) {
               return "tunnel";
            }
            break;
         case -1824756084:
            if (kind.equals("tcp_connect")) {
               return "connect";
            }
            break;
         case -1335210407:
            if (kind.equals("detour")) {
               return "tunnel";
            }
            break;
         case -1097094790:
            if (kind.equals("lookup")) {
               return "dns";
            }
            break;
         case -1081270014:
            if (kind.equals("masque")) {
               return "tunnel";
            }
            break;
         case -934610874:
            if (kind.equals("remote")) {
               return "connect";
            }
            break;
         case -880905839:
            if (kind.equals("target")) {
               return "connect";
            }
            break;
         case -793627125:
            if (kind.equals("app_dns")) {
               return "dns";
            }
            break;
         case -161319625:
            if (kind.equals("first_byte")) {
               return "http";
            }
            break;
         case -108859807:
            if (kind.equals("dns_rules")) {
               return "dns";
            }
            break;
         case 99625:
            if (kind.equals("dns")) {
               return "dns";
            }
            break;
         case 114939:
            if (kind.equals("tls")) {
               return "tunnel";
            }
            break;
         case 115649:
            if (kind.equals("udp")) {
               return "connect";
            }
            break;
         case 3005864:
            if (kind.equals("auth")) {
               return "tunnel";
            }
            break;
         case 3083120:
            if (kind.equals("dial")) {
               return "connect";
            }
            break;
         case 3213448:
            if (kind.equals("http")) {
               return "http";
            }
            break;
         case 3386882:
            if (kind.equals("node")) {
               return "tunnel";
            }
            break;
         case 3482174:
            if (kind.equals("quic")) {
               return "tunnel";
            }
            break;
         case 3641764:
            if (kind.equals("wake")) {
               return "tunnel";
            }
            break;
         case 94623425:
            if (kind.equals("chain")) {
               return "tunnel";
            }
            break;
         case 98629247:
            if (kind.equals("group")) {
               return "route";
            }
            break;
         case 108704329:
            if (kind.equals("route")) {
               return "route";
            }
            break;
         case 114035968:
            if (kind.equals("xhttp")) {
               return "tunnel";
            }
            break;
         case 486945101:
            if (kind.equals("target_tls")) {
               return "tls";
            }
            break;
         case 655311176:
            if (kind.equals("wg_handshake")) {
               return "tunnel";
            }
            break;
         case 679627927:
            if (kind.equals("transport_response")) {
               return "tunnel";
            }
            break;
         case 762417776:
            if (kind.equals("dns_member")) {
               return "dns";
            }
            break;
         case 1052964649:
            if (kind.equals("transport")) {
               return "tunnel";
            }
            break;
         case 1080652368:
            if (kind.equals("reality")) {
               return "tunnel";
            }
      }

      return "connect";
   }

   @NotNull
   public final RouteSummary routeFromStages(@NotNull List<TraceStage> stages) {
      Intrinsics.checkNotNullParameter(stages, "stages");
      Iterable $this$firstOrNull_1 = stages;
      int $i$f$firstOrNull_1_346 = 0;
      Iterator blocked = $this$firstOrNull_1.iterator();

      Object var10000;
      while (true) {
         if (!blocked.hasNext()) {
            var10000 = null;
            break;
         }

         Object element_1 = blocked.next();
         TraceStage it_2 = (TraceStage)element_1;
         int $i$a$_firstOrNull_AssistantLogic$routeFromStages$route$1_2_628_0 = 0;
         if (Intrinsics.areEqual(it_2.getKind(), "route") && (it_2.getParent() == 0 || it_2.getParent() == it_2.getId())) {
            var10000 = element_1;
            break;
         }
      }

      var10000 = (TraceStage)var10000;
      if ((TraceStage)var10000 == null) {
         Iterable $this$firstOrNull_3 = stages;
         int $i$f$firstOrNull_3_347 = 0;
         Iterator var23 = $this$firstOrNull_3.iterator();

         while (true) {
            if (!var23.hasNext()) {
               var10000 = null;
               break;
            }

            Object element_3 = var23.next();
            TraceStage it_4 = (TraceStage)element_3;
            int $i$a$_firstOrNull_AssistantLogic$routeFromStages$route$2_4_630_0 = 0;
            if (Intrinsics.areEqual(it_4.getKind(), "route")) {
               var10000 = element_3;
               break;
            }
         }

         var10000 = (TraceStage)var10000;
         if ((TraceStage)var10000 == null) {
            return new RouteSummary("", "", false, false);
         }
      }

      TraceStage route = (TraceStage)var10000;
      String action = route.attr("action");
      String outbound = route.attr("outbound");
      String outboundType = route.attr("outbound_type");
      boolean blockedx = StringsKt.startsWith(action, "reject", false) || Intrinsics.areEqual(outboundType, "block");
      boolean direct = !blockedx && (Intrinsics.areEqual(outboundType, "direct") || Intrinsics.areEqual(outbound, "direct-out"));
      if (!blockedx && !direct && outbound.length() != 0) {
         Object cur = null;
         cur = outbound;
         HashSet seen = new HashSet();

         while (seen.add(cur)) {
            Iterable $this$firstOrNull_5 = stages;
            int $i$f$firstOrNull_5_360 = 0;
            Iterator var14 = $this$firstOrNull_5.iterator();

            while (true) {
               if (!var14.hasNext()) {
                  var10000 = null;
                  break;
               }

               Object element_5 = var14.next();
               TraceStage it_6 = (TraceStage)element_5;
               int $i$a$_firstOrNull_AssistantLogic$routeFromStages$next$1_6_632_0 = 0;
               if (Intrinsics.areEqual(it_6.getKind(), "group") && Intrinsics.areEqual(it_6.getSubject(), cur)) {
                  var10000 = element_5;
                  break;
               }
            }

            TraceStage var11 = (TraceStage)var10000;
            if (var11 == null) {
               break;
            }

            String var32 = var11.attr("selected");
            if (var32 == null) {
               break;
            }

            int $i$a$_takeIf_AssistantLogic$routeFromStages$next$2_7_361_0 = 0;
            String var35 = var32.length() > 0 ? var32 : null;
            if (var35 == null) {
               break;
            }

            cur = var35;
         }

         if (Intrinsics.areEqual(cur, outbound)) {
            Iterable $this$firstOrNull_8 = stages;
            int $i$f$firstOrNull_8_365 = 0;
            Iterator var36 = $this$firstOrNull_8.iterator();

            while (true) {
               if (!var36.hasNext()) {
                  var10000 = null;
                  break;
               }

               Object element_8 = var36.next();
               TraceStage it_9 = (TraceStage)element_8;
               int $i$a$_firstOrNull_AssistantLogic$routeFromStages$1_9_634_0 = 0;
               if (Intrinsics.areEqual(it_9.getKind(), "dial") && it_9.getSubject().length() > 0) {
                  var10000 = element_8;
                  break;
               }
            }

            var10000 = (TraceStage)var10000;
            if ((TraceStage)var10000 != null) {
               TraceStage it_10 = (TraceStage)var10000;
               int $i$a$_let_AssistantLogic$routeFromStages$2_10_365_0 = 0;
               cur = it_10.getSubject();
            }
         }

         String exit = (String)(Intrinsics.areEqual(cur, outbound) ? "" : cur);
         return new RouteSummary(clean$default(this, outbound, 0, 2, null), clean$default(this, exit, 0, 2, null), false, false);
      } else {
         return new RouteSummary("", "", direct, blockedx);
      }
   }

   @NotNull
   public final String advice(
      @NotNull String outcome,
      @NotNull String failedStage,
      @NotNull List<String> findings,
      int httpStatus,
      boolean direct,
      boolean blocked,
      @NotNull String dnsServer
   ) {
      Intrinsics.checkNotNullParameter(outcome, "outcome");
      Intrinsics.checkNotNullParameter(failedStage, "failedStage");
      Intrinsics.checkNotNullParameter(findings, "findings");
      Intrinsics.checkNotNullParameter(dnsServer, "dnsServer");
      switch (outcome.hashCode()) {
         case -1313911455:
            if (outcome.equals("timeout")) {
               return "The check did not finish in time. Repeat it; if it times out again, switch to another exit.";
            }
            break;
         case 3035641:
            if (outcome.equals("busy")) {
               return "Another check is running. Repeat the check in a few seconds.";
            }
            break;
         case 662244260:
            if (outcome.equals("vpn_off")) {
               return "The VPN is off. Start it and repeat the check.";
            }
      }

      if (findings.contains("excluded_from_vpn")) {
         return "This app is excluded from the VPN, so its traffic bypasses L×Box. Change the app list in the VPN settings if it should go through the VPN.";
      } else if (blocked) {
         return "A routing rule blocks this address.";
      } else if (Intrinsics.areEqual(outcome, "ok")) {
         return httpStatus >= 400 ? "The site answered with an error itself; the network path works." : "The address opens through this route.";
      } else {
         var $this$any_1 = findings;
         int $i$f$any_1_403 = 0;
         boolean var10000;
         if ($this$any_1 instanceof Collection && ((Collection)$this$any_1).isEmpty()) {
            var10000 = false;
         } else {
            Iterator var11 = $this$any_1.iterator();

            while (true) {
               if (!var11.hasNext()) {
                  var10000 = false;
                  break;
               }

               Object element_1 = var11.next();
               String it_2 = (String)element_1;
               int $i$a$_any_AssistantLogic$advice$fakeIp$1_2_637_0 = 0;
               if (StringsKt.startsWith(it_2, "fakeip_", false)) {
                  var10000 = true;
                  break;
               }
            }
         }

         boolean fakeIp = var10000;
         switch (failedStage.hashCode()) {
            case -862547864:
               if (!failedStage.equals("tunnel")) {
                  return "The check failed. Repeat it or switch to another exit.";
               }
               break;
            case 99625:
               if (failedStage.equals("dns")) {
                  return fakeIp
                     ? "Cached DNS answers do not match. Restart the VPN and repeat the check."
                     : (
                        dnsServer.length() > 0
                           ? "The DNS server \"" + dnsServer + "\" does not respond. Check the DNS servers in L×Box."
                           : "The name does not resolve. Check the DNS servers in L×Box or try another exit."
                     );
               }

               return "The check failed. Repeat it or switch to another exit.";
            case 114939:
               if (failedStage.equals("tls")) {
                  return direct
                     ? "The site refuses the secure connection. Check the address or route it through a VPN exit."
                     : "The site refuses the secure connection through this exit. Try another exit or a direct route.";
               }

               return "The check failed. Repeat it or switch to another exit.";
            case 3213448:
               if (failedStage.equals("http")) {
                  return direct
                     ? "The site accepted the connection but did not answer. Try again later or route it through a VPN exit."
                     : "The site accepted the connection but did not answer. Try again later or switch to another exit.";
               }

               return "The check failed. Repeat it or switch to another exit.";
            case 108704329:
               if (failedStage.equals("route")) {
                  return "Routing failed for this address. Check the routing rules in L×Box.";
               }

               return "The check failed. Repeat it or switch to another exit.";
            case 951351530:
               if (!failedStage.equals("connect")) {
                  return "The check failed. Repeat it or switch to another exit.";
               }
               break;
            default:
               return "The check failed. Repeat it or switch to another exit.";
         }

         return findings.contains("reality_not_recognized")
            ? "The exit server does not accept the connection settings. Update the subscription or switch to another exit."
            : (
               findings.contains("quic_rejected")
                  ? "The network blocks QUIC to the exit server. Switch to an exit with another protocol."
                  : (
                     direct
                        ? "The site does not accept connections on the direct route. Check the address or route it through a VPN exit."
                        : "The exit server does not respond. Switch to another exit."
                  )
            );
      }
   }

   // $VF: synthetic method
   public static String advice$default(
      AssistantLogic var0, String var1, String var2, List var3, int var4, boolean var5, boolean var6, String var7, int var8, Object var9
   ) {
      if ((var8 & 64) != 0) {
         var7 = "";
      }

      return var0.advice(var1, var2, var3, var4, var5, var6, var7);
   }

   @Nullable
   public final String normalizeUrl(@Nullable String raw) {
      Object var12 = null;
      String var10000 = raw != null ? StringsKt.trim(raw).toString() : null;
      if (var10000 == null) {
         var10000 = "";
      }

      String t = var10000;
      if (t.length() != 0) {
         CharSequence $this$any_1 = t;
         int $i$f$any_1_436 = 0;
         int host = 0;

         while (true) {
            if (host >= $this$any_1.length()) {
               var12 = false;
               break;
            }

            char element_1 = $this$any_1.charAt(host);
            int $i$a$_any_AssistantLogic$normalizeUrl$1_2_639_0 = 0;
            if (CharsKt.isWhitespace(element_1) || Character.getType(element_1) == 15) {
               var12 = true;
               break;
            }

            host++;
         }

         if (!var12) {
            String withScheme = StringsKt.contains(t, "://", false) ? t : "https://" + t;
            var10000 = StringsKt.substringBefore(withScheme, "://", null).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
            String scheme = var10000;
            if (!Intrinsics.areEqual(scheme, "http") && !Intrinsics.areEqual(scheme, "https")) {
               return null;
            }

            String hostx = StringsKt.substringAfterLast(
               StringsKt.substringBefore$default(
                  StringsKt.substringBefore$default(
                     StringsKt.substringBefore$default(StringsKt.substringAfter$default(withScheme, "://", null, 2, null), '/', null, 2, null),
                     '?',
                     null,
                     2,
                     null
                  ),
                  '#',
                  null,
                  2,
                  null
               ),
               '@',
               null);
            if (hostx.length() != 0 && !StringsKt.startsWith(hostx, ":", false)) {
               return withScheme;
            }

            return null;
         }
      }

      return null;
   }

   @NotNull
   public final String connectionState(@NotNull String type, boolean enabled, boolean tunnelUp, @Nullable String coreState) {
      Intrinsics.checkNotNullParameter(type, "type");
      if (!enabled) {
         return "disabled";
      } else if (!tunnelUp) {
         return "down";
      } else {
         CharSequence var5 = coreState;
         if (var5 == null || var5.length() == 0) {
            return "unknown";
         } else {
            label200: {
               switch (type.hashCode()) {
                  case -1263171990:
                     if (!type.equals("openvpn")) {
                        return "unknown";
                     }
                     break label200;
                  case -940771008:
                     if (!type.equals("wireguard")) {
                        return "unknown";
                     }
                     break;
                  case -910128288:
                     if (!type.equals("openconnect")) {
                        return "unknown";
                     }
                     break label200;
                  case -688029601:
                     if (!type.equals("amneziawg")) {
                        return "unknown";
                     }
                     break;
                  case -57604358:
                     if (type.equals("tailscale")) {
                        switch (coreState.hashCode()) {
                           case -1079530081:
                              if (coreState.equals("Running")) {
                                 return "up";
                              }
                              break;
                           case -531116240:
                              if (coreState.equals("NoState")) {
                                 return "connecting";
                              }
                              break;
                           case -219666003:
                              if (coreState.equals("Stopped")) {
                                 return "down";
                              }
                              break;
                           case 1088399314:
                              if (coreState.equals("NeedsMachineAuth")) {
                                 return "needs_login";
                              }
                              break;
                           case 1381450848:
                              if (coreState.equals("Starting")) {
                                 return "connecting";
                              }
                              break;
                           case 1539730156:
                              if (coreState.equals("NeedsLogin")) {
                                 return "needs_login";
                              }
                        }

                        return "unknown";
                     }

                     return "unknown";
                  default:
                     return "unknown";
               }

               switch (coreState.hashCode()) {
                  case -1991633430:
                     if (coreState.equals("torn_down")) {
                        return "idle";
                     }
                     break;
                  case -1430646092:
                     if (coreState.equals("building")) {
                        return "connecting";
                     }
                     break;
                  case -1408417002:
                     if (coreState.equals("asleep")) {
                        return "idle";
                     }
                     break;
                  case -455156981:
                     if (coreState.equals("never_built")) {
                        return "idle";
                     }
                     break;
                  case 3739:
                     if (coreState.equals("up")) {
                        return "up";
                     }
                     break;
                  case 3089570:
                     if (coreState.equals("down")) {
                        return "down";
                     }
                     break;
                  case 270940796:
                     if (coreState.equals("disabled")) {
                        return "disabled";
                     }
               }

               return "unknown";
            }

            switch (coreState.hashCode()) {
               case -775651656:
                  if (coreState.equals("connecting")) {
                     return "connecting";
                  }
                  break;
               case -579210487:
                  if (coreState.equals("connected")) {
                     return "up";
                  }
                  break;
               case -36756878:
                  if (coreState.equals("auth-pending")) {
                     return "needs_login";
                  }
                  break;
               case 96784904:
                  if (coreState.equals("error")) {
                     return "down";
                  }
            }

            return "unknown";
         }
      }
   }

   @Nullable
   public final AssistantLogic.ApiResult parseBridgeReply(@Nullable Object reply) {
      Map var10000 = reply instanceof Map ? (Map)reply : null;
      if ((reply instanceof Map ? (Map)reply : null) == null) {
         return null;
      } else {
         Map m = var10000;
         Object var5 = m.get("status");
         Number var7 = var5 instanceof Number ? (Number)var5 : null;
         if ((var5 instanceof Number ? (Number)var5 : null) != null) {
            int status = var7.intValue();
            Object var6 = m.get("body");
            String var8 = var6 instanceof String ? (String)var6 : null;
            if ((var6 instanceof String ? (String)var6 : null) == null) {
               var8 = "";
            }

            String body = var8;
            return new AssistantLogic.ApiResult(status, body);
         } else {
            return null;
         }
      }
   }

   public final boolean isNotReady(@NotNull AssistantLogic.ApiResult r) {
      Intrinsics.checkNotNullParameter(r, "r");
      return r.getStatus() == 503 && StringsKt.contains(r.getBody(), "not_ready", false);
   }

   @NotNull
   public final AssistantLogic.BridgeStep bridgeStep(boolean launched, long sinceLaunchMs) {
      return !launched ? AssistantLogic.BridgeStep.LAUNCH : (sinceLaunchMs < 10000L ? AssistantLogic.BridgeStep.WAIT : AssistantLogic.BridgeStep.GIVE_UP);
   }

   @NotNull
   public final Pair<String, String> validateApiCall(@NotNull String method, @NotNull String path) {
      Intrinsics.checkNotNullParameter(method, "method");
      Intrinsics.checkNotNullParameter(path, "path");
      String p = StringsKt.trim(method).toString();
      Locale var10000 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      String var6 = p.toUpperCase(var10000);
      Intrinsics.checkNotNullExpressionValue(var6, "toUpperCase(...)");
      String m = var6;
      if (!API_METHODS.contains(m)) {
         throw new AssistantError("invalid_argument", "The method must be GET, POST, PUT, PATCH or DELETE.");
      } else {
         p = StringsKt.trim(path).toString();
         if (!StringsKt.startsWith(p, "/", false)) {
            throw new AssistantError("invalid_argument", "The path must start with /.");
         } else {
            return TuplesKt.to(m, p);
         }
      }
   }

   static {
      String[] var0 = new String[]{"app_dns", "lookup", "dns", "dns_member", "dns_rules"};
      DNS_KINDS = SetsKt.setOf(var0);
      var0 = new String[]{"GET", "POST", "PUT", "PATCH", "DELETE"};
      API_METHODS = SetsKt.setOf(var0);
   }

      public static final class ApiResult {
      private final int status;
      @NotNull
      private final String body;

      public ApiResult(int status, @NotNull String body) {

super();
         Intrinsics.checkNotNullParameter(body, "body");

         this.status = status;
         this.body = body;
      }

      public final int getStatus() {
         return this.status;
      }

      @NotNull
      public final String getBody() {
         return this.body;
      }

      public final int component1() {
         return this.status;
      }

      @NotNull
      public final String component2() {
         return this.body;
      }

      @NotNull
      public final AssistantLogic.ApiResult copy(int status, @NotNull String body) {
         Intrinsics.checkNotNullParameter(body, "body");
         return new AssistantLogic.ApiResult(status, body);
      }

      // $VF: synthetic method
      public static AssistantLogic.ApiResult copy$default(AssistantLogic.ApiResult var0, int var1, String var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var1 = var0.status;
         }

         if ((var3 & 2) != 0) {
            var2 = var0.body;
         }

         return var0.copy(var1, var2);
      }

      @NotNull
      @Override
      public String toString() {
         return "ApiResult(status=" + this.status + ", body=" + this.body + ")";
      }

      @Override
      public int hashCode() {
         int result = Integer.hashCode(this.status);
         return result * 31 + this.body.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         Object $VALUES = null;
         if (this == other) {
            return true;
         } else if (!(other instanceof AssistantLogic.ApiResult var2)) {
            return false;
         } else {
            return this.status != var2.status ? false : Intrinsics.areEqual(this.body, var2.body);
         }
      }
   }

      public static enum BridgeStep {
      LAUNCH,
      WAIT,
      GIVE_UP;

      // $VF: synthetic field
      private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($values());

      @NotNull
      public static EnumEntries<AssistantLogic.BridgeStep> getEntries() {
         return $ENTRIES;
      }

      // $VF: synthetic method
      private static final AssistantLogic.BridgeStep[] $values() {
         return new AssistantLogic.BridgeStep[]{LAUNCH, WAIT, GIVE_UP};
      }
   }

      public static final class FailedStage {
      @NotNull
      private final String stageClass;
      @NotNull
      private final String dnsServer;

      public FailedStage(@NotNull String stageClass, @NotNull String dnsServer) {

super();
         Intrinsics.checkNotNullParameter(stageClass, "stageClass");
         Intrinsics.checkNotNullParameter(dnsServer, "dnsServer");

         this.stageClass = stageClass;
         this.dnsServer = dnsServer;
      }

      @NotNull
      public final String getStageClass() {
         return this.stageClass;
      }

      @NotNull
      public final String getDnsServer() {
         return this.dnsServer;
      }

      @NotNull
      public final String component1() {
         return this.stageClass;
      }

      @NotNull
      public final String component2() {
         return this.dnsServer;
      }

      @NotNull
      public final AssistantLogic.FailedStage copy(@NotNull String stageClass, @NotNull String dnsServer) {
         Intrinsics.checkNotNullParameter(stageClass, "stageClass");
         Intrinsics.checkNotNullParameter(dnsServer, "dnsServer");
         return new AssistantLogic.FailedStage(stageClass, dnsServer);
      }

      // $VF: synthetic method
      public static AssistantLogic.FailedStage copy$default(AssistantLogic.FailedStage var0, String var1, String var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var1 = var0.stageClass;
         }

         if ((var3 & 2) != 0) {
            var2 = var0.dnsServer;
         }

         return var0.copy(var1, var2);
      }

      @NotNull
      @Override
      public String toString() {
         return "FailedStage(stageClass=" + this.stageClass + ", dnsServer=" + this.dnsServer + ")";
      }

      @Override
      public int hashCode() {
         int result = this.stageClass.hashCode();
         return result * 31 + this.dnsServer.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof AssistantLogic.FailedStage var2)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.stageClass, var2.stageClass) ? false : Intrinsics.areEqual(this.dnsServer, var2.dnsServer);
         }
      }
   }
}
