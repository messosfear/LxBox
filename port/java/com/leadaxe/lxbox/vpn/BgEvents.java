package com.leadaxe.lxbox.vpn;

import android.content.Intent;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBgEvents.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BgEvents.kt\ncom/leadaxe/lxbox/vpn/BgEvents\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,72:1\n1401#2,2:73\n*S KotlinDebug\n*F\n+ 1 BgEvents.kt\ncom/leadaxe/lxbox/vpn/BgEvents\n*L\n70#1:73,2\n*E\n"})
public final class BgEvents {
   @NotNull
   public static final BgEvents INSTANCE = new BgEvents();
   @NotNull
   public static final String EXTRA_LAUNCH_OPENCONNECT_TAG = "openconnect_tag";
   @NotNull
   public static final String EXTRA_LAUNCH_TAILDROP_TAG = "taildrop_tag";
   @NotNull
   public static final String EXTRA_EPOCH = "ts_epoch";
   @NotNull
   public static final String EXTRA_SEQ = "ts_seq";
   @NotNull
   public static final String EXTRA_STARTED_ELAPSED_MS = "started_elapsed_ms";
   @NotNull
   public static final String EXTRA_SESSION_ALLOW_BYPASS = "session_allow_bypass";

   private BgEvents() {
   }

   @NotNull
   public final Intent putWire(@NotNull Intent intent, @NotNull TunnelState.Wire w) {
      Intrinsics.checkNotNullParameter(intent, "intent");
      Intrinsics.checkNotNullParameter(w, "w");
      Intent var10000 = intent.putExtra("ts_epoch", w.getEpoch())
         .putExtra("ts_seq", w.getSeq())
         .putExtra("started_elapsed_ms", w.getSnapshot().getStartedElapsedMs())
         .putExtra("session_allow_bypass", w.getSnapshot().getSessionAllowBypass());
      Intrinsics.checkNotNullExpressionValue(var10000, "putExtra(...)");
      return var10000;
   }

   @Nullable
   public final TunnelState.Wire wireOf(@NotNull Intent intent) {
      Intrinsics.checkNotNullParameter(intent, "intent");
      if (!intent.hasExtra("ts_seq")) {
         return null;
      } else {
         VpnStatus var10000 = this.statusOf(intent.getStringExtra("status"));
         if (var10000 == null) {
            return null;
         } else {
            VpnStatus status = var10000;
            return new TunnelState.Wire(
               intent.getLongExtra("ts_epoch", 0L),
               intent.getLongExtra("ts_seq", 0L),
               new TunnelState.Snapshot(
                  status,
                  intent.getBooleanExtra("revoked", false),
                  intent.getLongExtra("started_elapsed_ms", 0L),
                  intent.getBooleanExtra("session_allow_bypass", false)
               )
            );
         }
      }
   }

   @NotNull
   public final Map<String, Object> wireToMap(@NotNull TunnelState.Wire w) {
      Intrinsics.checkNotNullParameter(w, "w");
      Pair[] var2 = new Pair[]{
         TuplesKt.to("status", w.getSnapshot().getStatus().name()),
         TuplesKt.to("revoked", w.getSnapshot().getRevoked()),
         TuplesKt.to("started_elapsed_ms", w.getSnapshot().getStartedElapsedMs()),
         TuplesKt.to("session_allow_bypass", w.getSnapshot().getSessionAllowBypass()),
         TuplesKt.to("ts_epoch", w.getEpoch()),
         TuplesKt.to("ts_seq", w.getSeq())
      };
      return MapsKt.mapOf(var2);
   }

   @Nullable
   public final TunnelState.Wire wireOf(@NotNull Map<?, ?> m) {
      Intrinsics.checkNotNullParameter(m, "m");
      Object var3 = m.get("status");
      VpnStatus var10000 = this.statusOf(var3 instanceof String ? (String)var3 : null);
      if (var10000 == null) {
         return null;
      } else {
         VpnStatus status = var10000;
         TunnelState.Wire var9;
         var3 = m.get("ts_epoch");
         Number var10002 = var3 instanceof Number ? (Number)var3 : null;
         if ((var3 instanceof Number ? (Number)var3 : null) != null) {
            long var10 = var10002.longValue();
            var3 = m.get("ts_seq");
            Number var10003 = var3 instanceof Number ? (Number)var3 : null;
            if ((var3 instanceof Number ? (Number)var3 : null) != null) {
               long var11 = var10003.longValue();
               var3 = m.get("revoked");
               boolean var10007 = (var3 instanceof Boolean ? (Boolean)var3 : null) != null ? var3 instanceof Boolean ? (Boolean)var3 : null : false;
               var3 = m.get("started_elapsed_ms");
               long var10008 = (var3 instanceof Number ? (Number)var3 : null) != null ? (var3 instanceof Number ? (Number)var3 : null).longValue() : 0L;
               var3 = m.get("session_allow_bypass");
               var9 = new TunnelState.Wire(
                  var10,
                  var11,
                  new TunnelState.Snapshot(
                     status,
                     var10007,
                     var10008,
                     (var3 instanceof Boolean ? (Boolean)var3 : null) != null ? var3 instanceof Boolean ? (Boolean)var3 : null : false
                  )
               );
               return var9;
            } else {
               return null;
            }
         } else {
            return null;
         }
      }
   }

   private final VpnStatus statusOf(String name) {
      Object[] $this$firstOrNull_1 = VpnStatus.values();
      int $i$f$firstOrNull_1_70 = 0;
      int var4 = 0;
      int var5 = $this$firstOrNull_1.length;

      Object var10000;
      while (true) {
         if (var4 >= var5) {
            var10000 = null;
            break;
         }

         Object element_1 = $this$firstOrNull_1[var4];
         int $i$a$_firstOrNull_BgEvents$statusOf$1_2_73_0 = 0;
         if (Intrinsics.areEqual(((VpnStatus)element_1).name(), name)) {
            var10000 = element_1;
            break;
         }

         var4++;
      }

      return (VpnStatus)var10000;
   }
}
