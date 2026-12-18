package com.leadaxe.lxbox.vpn;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBgEventPipe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BgEventPipe.kt\ncom/leadaxe/lxbox/vpn/PipeQueues\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,344:1\n1#2:345\n*E\n"})
public final class PipeQueues {
   @NotNull
   public static final PipeQueues.Companion Companion = new PipeQueues.Companion(null);
   private final int eventsMax;
   private final int logMax;
   private final int logBatchMax;
   @NotNull
   private final ArrayDeque<Pair<String, Object>> reliable;
   @NotNull
   private final ArrayDeque<Pair<String, Object>> events;
   @NotNull
   private final LinkedHashMap<String, Object> latest;
   @NotNull
   private final ArrayDeque<String> log;
   private long dropped;
   public static final int EVENTS_MAX = 512;
   public static final int LOG_MAX = 4096;
   public static final int LOG_BATCH_MAX = 200;

   public PipeQueues(int eventsMax, int logMax, int logBatchMax) {
      this.eventsMax = eventsMax;
      this.logMax = logMax;
      this.logBatchMax = logBatchMax;
      this.reliable = new ArrayDeque<>();
      this.events = new ArrayDeque<>();
      this.latest = new LinkedHashMap<>();
      this.log = new ArrayDeque<>();
   }

   // $VF: synthetic method
   public PipeQueues(int var1, int var2, int var3, int var4, DefaultConstructorMarker var5) {

      if ((var4 & 1) != 0) {
this(var1, var2, var3);
         var1 = 512;
      }

      if ((var4 & 2) != 0) {
         var2 = 4096;
      }

      if ((var4 & 4) != 0) {
         var3 = 200;
      }

   }

   public final long getDropped() {
      return this.dropped;
   }

   public final boolean isEmpty() {
      return this.reliable.isEmpty() && this.events.isEmpty() && this.latest.isEmpty() && this.log.isEmpty();
   }

   public final boolean getHasReliable() {
      return !this.reliable.isEmpty();
   }

   public final void reliable(@NotNull String stream, @Nullable Object value) {
      Intrinsics.checkNotNullParameter(stream, "stream");
      this.reliable.addLast(TuplesKt.to(stream, value));
   }

   public final void event(@NotNull String stream, @Nullable Object value) {
      Intrinsics.checkNotNullParameter(stream, "stream");
      if (this.events.size() >= this.eventsMax) {
         int var3 = this.dropped++;
      } else {
         this.events.addLast(TuplesKt.to(stream, value));
      }
   }

   public final void latest(@NotNull String stream, @Nullable Object value) {
      Intrinsics.checkNotNullParameter(stream, "stream");
      this.latest.put(stream, value);
   }

   public final void log(@NotNull String line) {
      Intrinsics.checkNotNullParameter(line, "line");
      if (this.log.size() >= this.logMax) {
         int var2 = this.dropped++;
      } else {
         this.log.addLast(line);
      }
   }

   public final void forget(@NotNull String stream) {
      Intrinsics.checkNotNullParameter(stream, "stream");
      this.latest.remove(stream);
      CollectionsKt.removeAll(this.events, (p0, p1) -> PipeQueues.forget$lambda$0(p0, p1));
      if (Intrinsics.areEqual(stream, "lxbox/coreLog")) {
         this.log.clear();
      }
   }

   @Nullable
   public final Pair<String, Object> next() {
      Pair it = this.reliable.pollFirst();
      if (it != null) {
         int $i$a$_let_PipeQueues$next$1_1_80_0 = 0;
         return it;
      } else {
         it = this.events.pollFirst();
         if (it != null) {
            int $i$a$_let_PipeQueues$next$2_2_81_0 = 0;
            return it;
         } else {
            Iterator itx = this.latest.entrySet().iterator();
            if (itx.hasNext()) {
               Object var10000 = itx.next();
               Intrinsics.checkNotNullExpressionValue(var10000, "next(...)");
               Entry e = (Entry)var10000;
               itx.remove();
               return TuplesKt.to(e.getKey(), e.getValue());
            } else if (this.log.isEmpty()) {
               return null;
            } else {
               ArrayList batch = new ArrayList(Math.min(this.log.size(), this.logBatchMax));

               while (batch.size() < this.logBatchMax) {
                  String var10001 = this.log.pollFirst();
                  if (var10001 == null) {
                     break;
                  }

                  batch.add(var10001);
               }

               return TuplesKt.to("lxbox/coreLog", batch);
            }
         }
      }
   }

   private static final boolean forget$lambda$0(String $stream, Pair it) {
      return Intrinsics.areEqual(it.getFirst(), $stream);
   }

   public PipeQueues() {

this(0, 0, 0, 7, null);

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
