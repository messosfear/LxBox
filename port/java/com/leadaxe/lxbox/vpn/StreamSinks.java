package com.leadaxe.lxbox.vpn;

import io.flutter.plugin.common.EventChannel.EventSink;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class StreamSinks {
   @NotNull
   public static final StreamSinks INSTANCE = new StreamSinks();
   @Nullable
   private static volatile EventSink ccStatusSink;
   @Nullable
   private static volatile EventSink ccOutboundsSink;
   @Nullable
   private static volatile EventSink ccGroupsSink;
   @Nullable
   private static volatile EventSink ccConnectionsSink;
   @Nullable
   private static volatile EventSink ccDnsQueriesSink;
   @Nullable
   private static volatile EventSink ccTailscaleSink;
   @Nullable
   private static volatile EventSink ccTailscalePingSink;
   @Nullable
   private static volatile EventSink ccConnectionTestSink;
   @Nullable
   private static volatile EventSink ccStunTestSink;
   @Nullable
   private static volatile EventSink ccNetworkQualitySink;
   @Nullable
   private static volatile EventSink ccOpenConnectSink;
   @Nullable
   private static volatile EventSink ccTaildropInboxSink;
   @NotNull
   private static final Map<String, StreamSinks.Slot> slots;

   private StreamSinks() {
   }

   @Nullable
   public final EventSink getCcStatusSink() {
      return ccStatusSink;
   }

   public final void setCcStatusSink(@Nullable EventSink var1) {
      ccStatusSink = var1;
   }

   @Nullable
   public final EventSink getCcOutboundsSink() {
      return ccOutboundsSink;
   }

   public final void setCcOutboundsSink(@Nullable EventSink var1) {
      ccOutboundsSink = var1;
   }

   @Nullable
   public final EventSink getCcGroupsSink() {
      return ccGroupsSink;
   }

   public final void setCcGroupsSink(@Nullable EventSink var1) {
      ccGroupsSink = var1;
   }

   @Nullable
   public final EventSink getCcConnectionsSink() {
      return ccConnectionsSink;
   }

   public final void setCcConnectionsSink(@Nullable EventSink var1) {
      ccConnectionsSink = var1;
   }

   @Nullable
   public final EventSink getCcDnsQueriesSink() {
      return ccDnsQueriesSink;
   }

   public final void setCcDnsQueriesSink(@Nullable EventSink var1) {
      ccDnsQueriesSink = var1;
   }

   @Nullable
   public final EventSink getCcTailscaleSink() {
      return ccTailscaleSink;
   }

   public final void setCcTailscaleSink(@Nullable EventSink var1) {
      ccTailscaleSink = var1;
   }

   @Nullable
   public final EventSink getCcTailscalePingSink() {
      return ccTailscalePingSink;
   }

   public final void setCcTailscalePingSink(@Nullable EventSink var1) {
      ccTailscalePingSink = var1;
   }

   @Nullable
   public final EventSink getCcConnectionTestSink() {
      return ccConnectionTestSink;
   }

   public final void setCcConnectionTestSink(@Nullable EventSink var1) {
      ccConnectionTestSink = var1;
   }

   @Nullable
   public final EventSink getCcStunTestSink() {
      return ccStunTestSink;
   }

   public final void setCcStunTestSink(@Nullable EventSink var1) {
      ccStunTestSink = var1;
   }

   @Nullable
   public final EventSink getCcNetworkQualitySink() {
      return ccNetworkQualitySink;
   }

   public final void setCcNetworkQualitySink(@Nullable EventSink var1) {
      ccNetworkQualitySink = var1;
   }

   @Nullable
   public final EventSink getCcOpenConnectSink() {
      return ccOpenConnectSink;
   }

   public final void setCcOpenConnectSink(@Nullable EventSink var1) {
      ccOpenConnectSink = var1;
   }

   @Nullable
   public final EventSink getCcTaildropInboxSink() {
      return ccTaildropInboxSink;
   }

   public final void setCcTaildropInboxSink(@Nullable EventSink var1) {
      ccTaildropInboxSink = var1;
   }

   public final boolean listen(@NotNull String stream) {
      Intrinsics.checkNotNullParameter(stream, "stream");
      if (Intrinsics.areEqual(stream, "lxbox/coreLog")) {
         BgEventPipe.INSTANCE.setLogListening(true);
         return true;
      } else {
         StreamSinks.Slot var10000 = slots.get(stream);
         if (var10000 == null) {
            return false;
         } else {
            StreamSinks.Slot slot = var10000;
            slot.getSet().invoke(new BgEventPipe.Sink(stream, slot.getCoalesce()));
            if (Intrinsics.areEqual(stream, "lxbox/cc/connections")) {
               BoxCommandClient var3 = ScreenCoreSession.INSTANCE.getClient();
               if (var3 != null) {
                  var3.reEmitScreenConnections();
               }
            }

            return true;
         }
      }
   }

   public final void cancel(@NotNull String stream) {
      Intrinsics.checkNotNullParameter(stream, "stream");
      if (Intrinsics.areEqual(stream, "lxbox/coreLog")) {
         BgEventPipe.INSTANCE.setLogListening(false);
      } else {
         StreamSinks.Slot var10000 = slots.get(stream);
         if (var10000 != null) {
            Function1 var2 = var10000.getSet();
            if (var2 != null) {
               var2.invoke(null);
            }
         }

         BgEventPipe.INSTANCE.forget(stream);
      }
   }

   public final void cancelAll() {
      for (StreamSinks.Slot slot : slots.values()) {
         slot.getSet().invoke(null);
      }

      BgEventPipe.INSTANCE.setLogListening(false);
   }

   private static final Unit slots$lambda$0(EventSink it) {
      ccStatusSink = it;
      return Unit.INSTANCE;
   }

   private static final Unit slots$lambda$1(EventSink it) {
      ccOutboundsSink = it;
      return Unit.INSTANCE;
   }

   private static final Unit slots$lambda$2(EventSink it) {
      ccGroupsSink = it;
      return Unit.INSTANCE;
   }

   private static final Unit slots$lambda$3(EventSink it) {
      ccConnectionsSink = it;
      return Unit.INSTANCE;
   }

   private static final Unit slots$lambda$4(EventSink it) {
      ccDnsQueriesSink = it;
      return Unit.INSTANCE;
   }

   private static final Unit slots$lambda$5(EventSink it) {
      ccTailscaleSink = it;
      return Unit.INSTANCE;
   }

   private static final Unit slots$lambda$6(EventSink it) {
      ccTailscalePingSink = it;
      return Unit.INSTANCE;
   }

   private static final Unit slots$lambda$7(EventSink it) {
      ccConnectionTestSink = it;
      return Unit.INSTANCE;
   }

   private static final Unit slots$lambda$8(EventSink it) {
      ccStunTestSink = it;
      return Unit.INSTANCE;
   }

   private static final Unit slots$lambda$9(EventSink it) {
      ccNetworkQualitySink = it;
      return Unit.INSTANCE;
   }

   private static final Unit slots$lambda$10(EventSink it) {
      ccOpenConnectSink = it;
      return Unit.INSTANCE;
   }

   private static final Unit slots$lambda$11(EventSink it) {
      ccTaildropInboxSink = it;
      return Unit.INSTANCE;
   }

   static {
      Pair[] var0 = new Pair[]{
         TuplesKt.to("lxbox/cc/status", new StreamSinks.Slot(true, (p0) -> StreamSinks.slots$lambda$0(p0))),
         TuplesKt.to("lxbox/cc/outbounds", new StreamSinks.Slot(true, (p0) -> StreamSinks.slots$lambda$1(p0))),
         TuplesKt.to("lxbox/cc/groups", new StreamSinks.Slot(true, (p0) -> StreamSinks.slots$lambda$2(p0))),
         TuplesKt.to("lxbox/cc/connections", new StreamSinks.Slot(true, (p0) -> StreamSinks.slots$lambda$3(p0))),
         TuplesKt.to("lxbox/cc/dns", new StreamSinks.Slot(false, (p0) -> StreamSinks.slots$lambda$4(p0))),
         TuplesKt.to("lxbox/cc/tailscale", new StreamSinks.Slot(true, (p0) -> StreamSinks.slots$lambda$5(p0))),
         TuplesKt.to("lxbox/cc/tailscale_ping", new StreamSinks.Slot(true, (p0) -> StreamSinks.slots$lambda$6(p0))),
         TuplesKt.to("lxbox/cc/connection_test", new StreamSinks.Slot(false, (p0) -> StreamSinks.slots$lambda$7(p0))),
         TuplesKt.to("lxbox/cc/stun_test", new StreamSinks.Slot(false, (p0) -> StreamSinks.slots$lambda$8(p0))),
         TuplesKt.to("lxbox/cc/network_quality", new StreamSinks.Slot(true, (p0) -> StreamSinks.slots$lambda$9(p0))),
         TuplesKt.to("lxbox/cc/openconnect", new StreamSinks.Slot(true, (p0) -> StreamSinks.slots$lambda$10(p0))),
         TuplesKt.to("lxbox/cc/taildrop_inbox", new StreamSinks.Slot(true, (p0) -> StreamSinks.slots$lambda$11(p0)))
      };
      slots = MapsKt.mapOf(var0);
   }

      private static final class Slot {
      private final boolean coalesce;
      @NotNull
      private final Function1<EventSink, Unit> set;

      public Slot(boolean coalesce, @NotNull Function1<? super EventSink, Unit> set) {

super();
         Intrinsics.checkNotNullParameter(set, "set");

         this.coalesce = coalesce;
         this.set = set;
      }

      public final boolean getCoalesce() {
         return this.coalesce;
      }

      @NotNull
      public final Function1<EventSink, Unit> getSet() {
         return this.set;
      }
   }
}
