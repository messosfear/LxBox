package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.leadaxe.lxbox.R.string;
import java.io.ByteArrayInputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@SourceDebugExtension({"SMAP\nTaildropClip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaildropClip.kt\ncom/leadaxe/lxbox/vpn/TaildropClip\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,267:1\n777#2:268\n873#2,2:269\n777#2:271\n873#2,2:272\n1391#2:274\n1480#2,5:275\n777#2:280\n873#2,2:281\n1807#2,3:283\n1586#2:287\n1661#2,3:288\n1#3:286\n*S KotlinDebug\n*F\n+ 1 TaildropClip.kt\ncom/leadaxe/lxbox/vpn/TaildropClip\n*L\n149#1:268\n149#1:269,2\n151#1:271\n151#1:272,2\n158#1:274\n158#1:275,5\n166#1:280\n166#1:281,2\n215#1:283,3\n261#1:287\n261#1:288,3\n*E\n"})
public final class TaildropClip {
   @NotNull
   public static final TaildropClip INSTANCE = new TaildropClip();
   @NotNull
   private static final String TAG = "TaildropClip";
   @NotNull
   private static final String PROCESS_TEXT_ALIAS = "com.leadaxe.lxbox.vpn.TaildropProcessTextActivity";
   @NotNull
   private static final ClipFeeds feeds = new ClipFeeds(0, 1, null);
   @NotNull
   private static final AtomicLong nextId = new AtomicLong(1L);
   @NotNull
   private static final CopyOnWriteArraySet<Runnable> listeners = new CopyOnWriteArraySet<>();
   @NotNull
   private static final Lazy main$delegate = LazyKt.lazy(TaildropClip::main_delegate$lambda$0);
   @NotNull
   private static final Lazy random$delegate = LazyKt.lazy(TaildropClip::random_delegate$lambda$0);
   private static volatile boolean available;

   private TaildropClip() {
   }

   @NotNull
   public final ClipFeeds getFeeds() {
      return feeds;
   }

   private final Handler getMain() {
      Lazy var1 = main$delegate;
      return (Handler)var1.getValue();
   }

   private final SecureRandom getRandom() {
      Lazy var1 = random$delegate;
      return (SecureRandom)var1.getValue();
   }

   public final boolean getAvailable() {
      return available;
   }

   public final void addListener(@NotNull Runnable l) {
      Intrinsics.checkNotNullParameter(l, "l");
      listeners.add(l);
   }

   public final void removeListener(@NotNull Runnable l) {
      Intrinsics.checkNotNullParameter(l, "l");
      listeners.remove(l);
   }

   private final void changed() {
      if (!listeners.isEmpty()) {
         this.getMain().post(TaildropClip::changed$lambda$0);
      }
   }

   public final void clear(@NotNull String tag, @NotNull String peerId) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(peerId, "peerId");
      feeds.clear(tag, peerId);
      this.changed();
   }

   public final void addIncoming(@NotNull String tag, @NotNull String peerId, @NotNull String kind, @NotNull String text) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(peerId, "peerId");
      Intrinsics.checkNotNullParameter(kind, "kind");
      Intrinsics.checkNotNullParameter(text, "text");
      if (tag.length() != 0 && peerId.length() != 0) {
         feeds.add(tag, peerId, new ClipMessage(nextId.getAndIncrement(), false, kind, text, System.currentTimeMillis(), null, null, 96, null));
         this.changed();
      }
   }

   @Nullable
   public final Triple<String, String, String> remembered(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      return NativeCache.INSTANCE.clipTarget(ctx);
   }

   public final void remember(@NotNull Context ctx, @NotNull ClipTarget t) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(t, "t");
      NativeCache.INSTANCE.setClipTarget(ctx, t.getTag(), t.getPeerId(), t.getName());
   }

   public final int getBLOCK_NEED_VPN() {
      return string.clip_need_vpn;
   }

   public final int getBLOCK_TAILDROP_OFF() {
      return string.clip_taildrop_off;
   }

   public final int getBLOCK_NO_DEVICES() {
      return string.clip_no_devices;
   }

   @NotNull
   public final ClipTargets targets(@Nullable List<? extends Map<String, ? extends Object>> snapshot, @NotNull Set<String> off) {
      Intrinsics.checkNotNullParameter(off, "off");
      List var10000 = snapshot;
      if (snapshot == null) {
         var10000 = CollectionsKt.emptyList();
      }

      Iterable nodes = var10000;
      int $i$f$filter_1_149 = 0;
      var destination_2 = new ArrayList();
      int $i$f$filterTo_2_268 = 0;

      for (Object element_2 : nodes) {
         Map it_3 = (Map)element_2;
         int $i$a$_filter_TaildropClip$targets$running$1_3_269_0 = 0;
         if (Intrinsics.areEqual(it_3.get("backend_state"), "Running")) {
            destination_2.add(element_2);
         }
      }

      List running = (List)destination_2;
      if (running.isEmpty()) {
         return new ClipTargets(this.getBLOCK_NEED_VPN(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
      } else {
         Iterable $this$filter_4 = running;
         int $i$f$filter_4_151 = 0;
         var destination_5 = new ArrayList();
         int $i$f$filterTo_5_271 = 0;

         for (Object element_5 : $this$filter_4) {
            Map it_6 = (Map)element_5;
            int $i$a$_filter_TaildropClip$targets$nodes$1_6_272_0 = 0;
            Object var10001 = it_6.get("tag");
            if (var10001 == null) {
               var10001 = "";
            }

            if (!off.contains(String.valueOf(var10001))) {
               destination_5.add(element_5);
            }
         }

         List nodesx = (List)destination_5;
         if (nodesx.isEmpty()) {
            return new ClipTargets(this.getBLOCK_TAILDROP_OFF(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
         } else {
            ArrayList all = new ArrayList();

            for (Map n : (Map)nodesx) {
               if (!Intrinsics.areEqual(n.get("can_share_files"), false)) {
                  var10000 = (List)n.get("tag");
                  if (var10000 == null) {
                     var10000 = "";
                  }

                  String tag = String.valueOf(var10000);
                  Iterable $this$flatMap_7 = (Iterable)n.get("user_groups");
                  var10000 = $this$flatMap_7 instanceof List ? (List)$this$flatMap_7 : null;
                  if (($this$flatMap_7 instanceof List ? (List)$this$flatMap_7 : null) != null) {
                     List groups = var10000;
                     $this$flatMap_7 = groups;
                     int $i$f$flatMap_7_158 = 0;
                     var destination_8 = new ArrayList();
                     int $i$f$flatMapTo_8_274 = 0;

                     for (Object element_8 : $this$flatMap_7) {
                        Map it_9 = (Map)element_8;
                        int $i$a$_flatMap_TaildropClip$targets$1_9_276_0 = 0;
                        Object var20 = it_9.get("peers");
                        var10000 = var20 instanceof List ? (List)var20 : null;
                        if ((var20 instanceof List ? (List)var20 : null) == null) {
                           var10000 = CollectionsKt.emptyList();
                        }

                        Iterable list_8 = var10000;
                        CollectionsKt.addAll(destination_8, list_8);
                     }

                     for (Map p : (List)destination_8) {
                        if (Intrinsics.areEqual(p.get("can_receive_files"), true) && !Intrinsics.areEqual(p.get("sharee_node"), true)) {
                           var10000 = (List)p.get("stable_id");
                           if (var10000 == null) {
                              var10000 = "";
                           }

                           String id = String.valueOf(var10000);
                           if (id.length() != 0) {
                              ClipTarget var55;
                              Object var10005 = p.get("host_name");
                              if (var10005 == null) {
                                 var10005 = "";
                              }

                              var55 = new ClipTarget(
                                 tag, id, String.valueOf(var10005), Intrinsics.areEqual(p.get("online"), true)
                              );
                              all.add(var55);
                           }
                        }
                     }
                  }
               }
            }

            var10000 = all;
            Function1[] var25 = new Function1[]{(p0) -> TaildropClip.targets$lambda$3(p0), (p0) -> TaildropClip.targets$lambda$4(p0)};
            CollectionsKt.sortWith(var10000, ComparisonsKt.compareBy(var25));
            Iterable $this$filter_10 = all;
            $i$f$filterTo_2_268 = 0;
            var destination_11 = new ArrayList();
            int $i$f$filterTo_11_280 = 0;

            for (Object element_11 : $this$filter_10) {
               ClipTarget it_12 = (ClipTarget)element_11;
               int $i$a$_filter_TaildropClip$targets$online$1_12_281_0 = 0;
               if (it_12.getOnline()) {
                  destination_11.add(element_11);
               }
            }

            List online = (List)destination_11;
            return new ClipTargets(online.isEmpty() ? this.getBLOCK_NO_DEVICES() : null, online, all);
         }
      }
   }

   public final int bodySize(@NotNull TaildropServiceFiles.Spec spec, @NotNull String kind, @NotNull String value) {
      Intrinsics.checkNotNullParameter(spec, "spec");
      Intrinsics.checkNotNullParameter(kind, "kind");
      Intrinsics.checkNotNullParameter(value, "value");
      TaildropServiceFiles var10000 = TaildropServiceFiles.INSTANCE;
      JSONArray var10002 = new JSONArray().put(TaildropServiceFiles.INSTANCE.command$app_debug(kind, value));
      Intrinsics.checkNotNullExpressionValue(var10002, "put(...)");
      return var10000.body$app_debug(spec, var10002).length;
   }

   public final void send(@NotNull Context ctx, @NotNull ClipTarget t, @NotNull String kind, @NotNull String value) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(t, "t");
      Intrinsics.checkNotNullParameter(kind, "kind");
      Intrinsics.checkNotNullParameter(value, "value");
      Context app = ctx.getApplicationContext();
      ClipMessage msg = new ClipMessage(nextId.getAndIncrement(), true, kind, value, System.currentTimeMillis(), "sending", null, 64, null);
      feeds.add(t.getTag(), t.getPeerId(), msg);
      this.changed();
      TaildropServiceFiles var10000 = TaildropServiceFiles.INSTANCE;
      Intrinsics.checkNotNull(app);
      TaildropServiceFiles.Spec spec = var10000.spec(app);
      if (spec == null) {
         L10n var15 = L10n.INSTANCE;
         int var16 = string.taildrop_failed_title;
         Object[] var12 = new Object[]{t.getName()};
         send$done(t, msg, "error", var15.str(app, var16, var12));
      } else {
         JSONArray commands = new JSONArray().put(TaildropServiceFiles.INSTANCE.command$app_debug(kind, value));
         var10000 = TaildropServiceFiles.INSTANCE;
         Intrinsics.checkNotNull(commands);
         TaildropServiceFiles.Built b = var10000.build$app_debug(spec, commands, System.currentTimeMillis(), this.getRandom());
         if (b instanceof TaildropServiceFiles.Built.Ok) {
            Taildrop.Item item = new Taildrop.Item(
               ((TaildropServiceFiles.Built.Ok)b).getName(),
               ((TaildropServiceFiles.Built.Ok)b).getBytes().length,
               new ByteArrayInputStream(((TaildropServiceFiles.Built.Ok)b).getBytes())
            );
            boolean started = Taildrop.INSTANCE
               .send(app, t.getTag(), t.getPeerId(), t.getName(), CollectionsKt.listOf(item), true, (p0, p1, p2, p3) -> TaildropClip.send$lambda$0(p0, p1, p2, p3));
            if (!started) {
               send$done(t, msg, "error", L10n.INSTANCE.str(app, string.taildrop_reason_vpn_off));
            }
         } else if (b instanceof TaildropServiceFiles.Built.TooLarge) {
            send$done(t, msg, "error", L10n.INSTANCE.str(app, string.clip_too_large));
         } else {
            if (!Intrinsics.areEqual(b, TaildropServiceFiles.Built.Unsupported.INSTANCE)) {
               throw new NoWhenBranchMatchedException();
            }

            L10n var10003 = L10n.INSTANCE;
            int var10005 = string.taildrop_failed_title;
            Object[] var13 = new Object[]{t.getName()};
            send$done(t, msg, "error", var10003.str(app, var10005, var13));
         }
      }
   }

   public final boolean hasTaildropNode$app_debug(@NotNull String configJson) {
      Intrinsics.checkNotNullParameter(configJson, "configJson");
      TaildropClip var2 = this;

      Object $this$hasTaildropNode_u24lambda_u240_1;
      try {
         $this$hasTaildropNode_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_TaildropClip$hasTaildropNode$1_1_213_0 = 0;
         JSONArray var10000 = new JSONObject(configJson).optJSONArray("endpoints");
         if (var10000 == null) {
            return false;
         }

         JSONArray eps_1 = var10000;
         Iterable $this$any_2 = (Iterable)RangesKt.until(0, eps_1.length());
         int $i$f$any_2_215 = 0;
         boolean var17;
         if ($this$any_2 instanceof Collection && ((Collection)$this$any_2).isEmpty()) {
            var17 = false;
         } else {
            Iterator var8 = $this$any_2.iterator();

            while (true) {
               if (!var8.hasNext()) {
                  var17 = false;
                  break;
               }

               int element_2 = ((IntIterator)var8).nextInt();
               int $i$a$_any_TaildropClip$hasTaildropNode$1$1_3_284_1 = 0;
               JSONObject ep_3 = eps_1.optJSONObject(element_2);
               if (ep_3 != null && Intrinsics.areEqual(ep_3.optString("type"), "tailscale") && !ep_3.optBoolean("disable_taildrop", false)) {
                  var17 = true;
                  break;
               }
            }
         }

         $this$hasTaildropNode_u24lambda_u240_1 = (TaildropClip)KotlinResult.ok(var17);
      } catch (Throwable var13) {
         $this$hasTaildropNode_u24lambda_u240_1 = (TaildropClip)KotlinResult.ok(ResultKt.createFailure(var13));
      }

      Boolean var16 = false;
      return (Boolean)(KotlinResult.isFailure($this$hasTaildropNode_u24lambda_u240_1) ? var16 : $this$hasTaildropNode_u24lambda_u240_1);
   }

   public final boolean onConfig(@NotNull Context ctx, @NotNull String configJson) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(configJson, "configJson");
      return setAvailable$default(this, ctx, this.hasTaildropNode$app_debug(configJson), false, 4, null);
   }

   public final void onVpnStopped(@Nullable Context ctx) {
      feeds.clearAll();
      this.changed();
      if (ctx != null) {
         setAvailable$default(this, ctx, false, false, 4, null);
      } else {
         available = false;
      }
   }

   public final void syncOnProcessStart(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      this.setAvailable(ctx, false, true);
   }

   private final boolean setAvailable(Context ctx, boolean value, boolean force) {
      boolean was = available;
      available = value;
      if (was == value && !force) {
         return false;
      } else {
         PackageManager pm = ctx.getPackageManager();
         int state = value ? 1 : 2;
         String[] cls = new String[]{TaildropShareActivity.class.getName(), "com.leadaxe.lxbox.vpn.TaildropProcessTextActivity"};

         for (String clsx : CollectionsKt.listOf(cls)) {
            TaildropClip var9 = this;

            Object $this$setAvailable_u24lambda_u240_1;
            try {
               $this$setAvailable_u24lambda_u240_1 = var9;
               int $i$a$_runCatching_TaildropClip$setAvailable$1_1_246_0 = 0;
               ComponentName cn_1 = new ComponentName(ctx.getPackageName(), clsx);
               if (pm.getComponentEnabledSetting(cn_1) != state) {
                  pm.setComponentEnabledSetting(cn_1, state, 1);
               }

               $this$setAvailable_u24lambda_u240_1 = (TaildropClip)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var13) {
               $this$setAvailable_u24lambda_u240_1 = (TaildropClip)KotlinResult.ok(ResultKt.createFailure(var13));
            }

            Throwable var10000 = KotlinResult.exceptionOrNull($this$setAvailable_u24lambda_u240_1);
            if (var10000 != null) {
               $this$setAvailable_u24lambda_u240_1 = var10000;
               int $i$a$_onFailure_TaildropClip$setAvailable$2_3_251_0 = 0;
               Log.w("TaildropClip", "component state failed: " + $this$setAvailable_u24lambda_u240_1.getClass().getSimpleName());
            }
         }

         return was != value;
      }
   }

   // $VF: synthetic method
   static boolean setAvailable$default(TaildropClip var0, Context var1, boolean var2, boolean var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = false;
      }

      return var0.setAvailable(var1, var2, var3);
   }

   @NotNull
   public final Map<String, Object> state(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Pair[] var2 = new Pair[3];
      Pair[] var10000 = var2;
      byte var10001 = 0;
      String var10002 = "target";
      Triple var10003 = this.remembered(ctx);
      Map var28;
      if (var10003 != null) {
         Triple var5 = var10003;
         String var18 = "target";
         byte var17 = 0;
         int $i$a$_let_TaildropClip$state$1_1_258_0 = 0;
         String tag_1 = (String)var5.component1();
         String peer_1 = (String)var5.component2();
         String name_1 = (String)var5.component3();
         Pair[] var10 = new Pair[]{TuplesKt.to("tag", tag_1), TuplesKt.to("peer_id", peer_1), TuplesKt.to("name", name_1)};
         Map var19 = MapsKt.mapOf(var10);
         var10000 = var2;
         var10001 = var17;
         var10002 = var18;
         var28 = var19;
      } else {
         var28 = null;
      }

      var10000[var10001] = TuplesKt.to(var10002, var28);
      Iterable var3 = feeds.counts();
      String var26 = "feeds";
      byte var25 = 1;
      int $i$f$map_2_261 = 0;
      var destination_3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));
      int $i$f$mapTo_3_287 = 0;

      for (Object item_3 : var3) {
         Triple var24 = (Triple)item_3;
         int $i$a$_map_TaildropClip$state$2_4_289_0 = 0;
         String tag_4 = (String)var24.component1();
         String peer_4 = (String)var24.component2();
         int n_4 = ((Number)var24.component3()).intValue();
         Pair[] var15 = new Pair[]{TuplesKt.to("tag", tag_4), TuplesKt.to("peer_id", peer_4), TuplesKt.to("messages", n_4)};
         destination_3.add(MapsKt.mapOf(var15));
      }

      List var27 = (List)destination_3;
      var2[var25] = TuplesKt.to(var26, var27);
      var2[2] = TuplesKt.to("available", available);
      return MapsKt.mapOf(var2);
   }

   private static final Handler main_delegate$lambda$0() {
      return new Handler(Looper.getMainLooper());
   }

   private static final SecureRandom random_delegate$lambda$0() {
      return new SecureRandom();
   }

   private static final void changed$lambda$0() {
      Iterator var10000 = listeners.iterator();
      Intrinsics.checkNotNullExpressionValue(var10000, "iterator(...)");
      Iterator var0 = var10000;

      while (var0.hasNext()) {
         Runnable l = (Runnable)var0.next();
         TaildropClip var2 = INSTANCE;

         try {
            int $i$a$_runCatching_TaildropClip$changed$1$1_1_113_0 = 0;
            l.run();
            Object var6 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var5) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
         }
      }
   }

   private static final Comparable targets$lambda$3(ClipTarget it) {
      Intrinsics.checkNotNullParameter(it, "it");
      String var10000 = it.getName().toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
      return var10000;
   }

   private static final Comparable targets$lambda$4(ClipTarget it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return it.getTag();
   }

   private static final void send$done(ClipTarget $t, ClipMessage msg, String status, String error) {
      feeds.update($t.getTag(), $t.getPeerId(), msg.getId(), status, error);
      INSTANCE.changed();
   }

   private static final void send$lambda$0(ClipTarget $t, ClipMessage $msg, String status, String err) {
      Intrinsics.checkNotNullParameter(status, "status");
      if (Intrinsics.areEqual(status, "sent")) {
         send$done($t, $msg, "sent", null);
      } else {
         String var10003 = err;
         if (err == null) {
            var10003 = status;
         }

         send$done($t, $msg, "error", var10003);
      }
   }
}
