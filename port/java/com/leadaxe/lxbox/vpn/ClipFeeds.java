package com.leadaxe.lxbox.vpn;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nTaildropClip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaildropClip.kt\ncom/leadaxe/lxbox/vpn/ClipFeeds\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,267:1\n410#2,7:268\n534#2,7:282\n363#3,7:275\n129#4:289\n158#4,3:290\n*S KotlinDebug\n*F\n+ 1 TaildropClip.kt\ncom/leadaxe/lxbox/vpn/ClipFeeds\n*L\n38#1:268,7\n69#1:282,7\n52#1:275,7\n69#1:289\n69#1:290,3\n*E\n"})
public final class ClipFeeds {
   @NotNull
   public static final ClipFeeds.Companion Companion = new ClipFeeds.Companion(null);
   private final int max;
   @NotNull
   private final LinkedHashMap<Pair<String, String>, ArrayList<ClipMessage>> feeds;
   public static final int MAX_MESSAGES = 50;

   public ClipFeeds(int max) {
      this.max = max;
      this.feeds = new LinkedHashMap<>();
   }

   // $VF: synthetic method
   public ClipFeeds(int var1, int var2, DefaultConstructorMarker var3) {

      if ((var2 & 1) != 0) {
this(var1);
         var1 = 50;
      }

   }

   public final synchronized void add(@NotNull String tag, @NotNull String peerId, @NotNull ClipMessage msg) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(peerId, "peerId");
      Intrinsics.checkNotNullParameter(msg, "msg");
      Map var5 = this.feeds;
      Object key_1 = TuplesKt.to(tag, peerId);
      int $i$f$getOrPut_1_38 = 0;
      Object value_1 = var5.get(key_1);
      Object var10000;
      if (value_1 == null) {
         int $i$a$_getOrPut_ClipFeeds$add$list$1_2_270_0 = 0;
         Object answer_1 = new ArrayList();
         var5.put(key_1, answer_1);
         var10000 = answer_1;
      } else {
         var10000 = value_1;
      }

      ArrayList list = (ArrayList)var10000;
      list.add(msg);

      while (list.size() > this.max) {
         list.remove(0);
      }
   }

   @NotNull
   public final synchronized List<ClipMessage> messages(@NotNull String tag, @NotNull String peerId) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(peerId, "peerId");
      ArrayList var10000 = this.feeds.get(TuplesKt.to(tag, peerId));
      List var3 = var10000 != null ? CollectionsKt.toList(var10000) : null;
      if (var3 == null) {
         var3 = CollectionsKt.emptyList();
      }

      return var3;
   }

   public final synchronized boolean update(@NotNull String tag, @NotNull String peerId, long id, @NotNull String status, @Nullable String error) {
      Object var16 = null;
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(peerId, "peerId");
      Intrinsics.checkNotNullParameter(status, "status");
      ArrayList var10000 = this.feeds.get(TuplesKt.to(tag, peerId));
      if (var10000 == null) {
         return false;
      } else {
         ArrayList list = var10000;
         List $this$indexOfFirst_1 = list;
         int $i$f$indexOfFirst_1_52 = 0;
         int index_1 = 0;
         Iterator var12 = $this$indexOfFirst_1.iterator();

         while (true) {
            if (!var12.hasNext()) {
               var16 = -1;
               break;
            }

            Object item_1 = var12.next();
            ClipMessage it_2 = (ClipMessage)item_1;
            int $i$a$_indexOfFirst_ClipFeeds$update$i$1_2_277_0 = 0;
            if (it_2.getId() == id) {
               var16 = index_1;
               break;
            }

            index_1++;
         }

         int i = (Integer)var16;
         if (i < 0) {
            return false;
         } else {
            Object var10002 = list.get(i);
            Intrinsics.checkNotNullExpressionValue(var10002, "get(...)");
            list.set(i, ClipMessage.copy$default((ClipMessage)var10002, 0L, false, null, null, 0L, status, error, 31, null));
            return true;
         }
      }
   }

   public final synchronized void clear(@NotNull String tag, @NotNull String peerId) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(peerId, "peerId");
      this.feeds.remove(TuplesKt.to(tag, peerId));
   }

   public final synchronized void clearAll() {
      this.feeds.clear();
   }

   @NotNull
   public final synchronized List<Triple<String, String, Integer>> counts() {
      Map $this$filterValues_1 = this.feeds;
      int $i$f$filterValues_1_69 = 0;
      LinkedHashMap result_1 = new LinkedHashMap();

      for (Entry entry_1 : $this$filterValues_1.entrySet()) {
         ArrayList it_2 = (ArrayList)entry_1.getValue();
         int $i$a$_filterValues_ClipFeeds$counts$1_2_284_0 = 0;
         if (!it_2.isEmpty()) {
            result_1.put(entry_1.getKey(), entry_1.getValue());
         }
      }

      $this$filterValues_1 = result_1;
      $i$f$filterValues_1_69 = 0;
      var destination_4 = new ArrayList($this$filterValues_1.size());
      int $i$f$mapTo_4_289 = 0;

      for (Entry item_4 : $this$filterValues_1.entrySet()) {
         int $i$a$_map_ClipFeeds$counts$2_5_291_0 = 0;
         Pair k_5 = (Pair)item_4.getKey();
         ArrayList v_5 = (ArrayList)item_4.getValue();
         destination_4.add(new Triple(k_5.getFirst(), k_5.getSecond(), v_5.size()));
      }

      return (List<Triple<String, String, Integer>>)destination_4;
   }

   public ClipFeeds() {

this(0, 1, null);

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
