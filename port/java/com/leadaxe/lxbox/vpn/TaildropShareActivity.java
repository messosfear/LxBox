package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.Activity;
import android.app.AlertDialog.Builder;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import com.leadaxe.lxbox.R.string;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nTaildropShareActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaildropShareActivity.kt\ncom/leadaxe/lxbox/vpn/TaildropShareActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,160:1\n1#2:161\n777#3:162\n873#3,2:163\n777#3:165\n873#3,2:166\n1586#3:168\n1661#3,3:169\n1586#3:174\n1661#3,3:175\n37#4,2:172\n37#4,2:178\n*S KotlinDebug\n*F\n+ 1 TaildropShareActivity.kt\ncom/leadaxe/lxbox/vpn/TaildropShareActivity\n*L\n78#1:162\n78#1:163,2\n79#1:165\n79#1:166,2\n85#1:168\n85#1:169,3\n105#1:174\n105#1:175,3\n85#1:172,2\n105#1:178,2\n*E\n"})
public final class TaildropShareActivity extends Activity {
   @NotNull
   public static final TaildropShareActivity.Companion Companion = new TaildropShareActivity.Companion(null);
   @NotNull
   private final ArrayList<Uri> uris = new ArrayList<>();
   @Nullable
   private String text;

   protected void onCreate(@Nullable Bundle savedInstanceState) {
      super.onCreate(savedInstanceState);
      this.readIntent(this.getIntent());
      if (this.uris.isEmpty()) {
         CharSequence cc = this.text;
         if (cc == null || cc.length() == 0) {
            this.toast(L10n.INSTANCE.str((Context)this, string.taildrop_nothing_to_send));
            this.finish();
            return;
         }
      }

      if (this.uris.isEmpty()) {
         this.startActivity(TaildropClipActivity.Companion.intent((Context)this).putExtra("clip_text", this.text));
         this.finish();
      } else {
         ServiceCommandClient cc = CoreSession.INSTANCE.getClient();
         if (TunnelState.INSTANCE.getStatus() == VpnStatus.Started && cc != null) {
            new Thread((p0) -> TaildropShareActivity.onCreate$lambda$0(this, p0)).start();
         } else {
            this.message(L10n.INSTANCE.str((Context)this, string.taildrop_need_vpn));
         }
      }
   }

   private final void readIntent(Intent intent) {
      if (intent != null) {
         String clip = intent.getAction();
         if (clip != null) {
            switch (clip.hashCode()) {
               case -1173264947:
                  if (clip.equals("android.intent.action.SEND")) {
                     Uri stream = (Uri)intent.getParcelableExtra("android.intent.extra.STREAM");
                     if (stream != null) {
                        this.uris.add(stream);
                     } else {
                        CharSequence var10001 = intent.getCharSequenceExtra("android.intent.extra.TEXT");
                        this.text = var10001 != null ? var10001.toString() : null;
                     }
                  }
                  break;
               case -58484670:
                  if (clip.equals("android.intent.action.SEND_MULTIPLE")) {
                     ArrayList i = intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
                     if (i != null) {
                        List var4 = CollectionsKt.filterNotNull(i);
                        if (var4 != null) {
                           int $i$a$_let_TaildropShareActivity$readIntent$1_1_68_0 = 0;
                           this.uris.addAll(var4);
                        }
                     }
                  }
            }
         }

         if (this.uris.isEmpty() && this.text == null) {
            ClipData var10000 = intent.getClipData();
            if (var10000 == null) {
               return;
            }

            ClipData clipx = var10000;
            int i = 0;

            for (int var11 = clipx.getItemCount(); i < var11; i++) {
               Uri var13 = clipx.getItemAt(i).getUri();
               if (var13 != null) {
                  Uri it_2 = var13;
                  int $i$a$_let_TaildropShareActivity$readIntent$2_2_73_0 = 0;
                  this.uris.add(it_2);
               }
            }
         }
      }
   }

   private final void onSnapshot(List<? extends Map<String, ? extends Object>> snapshot, Set<String> off) {
      List var10000 = snapshot;
      if (snapshot == null) {
         var10000 = CollectionsKt.emptyList();
      }

      Iterable nodes = var10000;
      int $i$f$filter_1_78 = 0;
      var destination_2 = new ArrayList();
      int $i$f$filterTo_2_162 = 0;

      for (Object element_2 : nodes) {
         Map it_3 = (Map)element_2;
         int $i$a$_filter_TaildropShareActivity$onSnapshot$running$1_3_163_0 = 0;
         if (Intrinsics.areEqual(it_3.get("backend_state"), "Running")) {
            destination_2.add(element_2);
         }
      }

      List running = (List)destination_2;
      Iterable $this$filter_4 = running;
      int $i$f$filter_4_79 = 0;
      var destination_5 = new ArrayList();
      int $i$f$filterTo_5_165 = 0;

      for (Object element_5 : $this$filter_4) {
         Map it_6 = (Map)element_5;
         int $i$a$_filter_TaildropShareActivity$onSnapshot$nodes$1_6_166_0 = 0;
         Object var10001 = it_6.get("tag");
         if (var10001 == null) {
            var10001 = "";
         }

         if (!off.contains(String.valueOf(var10001))) {
            destination_5.add(element_5);
         }
      }

      List nodesx = (List)destination_5;
      if (!running.isEmpty() && nodesx.isEmpty()) {
         this.message(L10n.INSTANCE.str((Context)this, string.taildrop_off_all));
      } else if (nodesx.isEmpty()) {
         this.message(L10n.INSTANCE.str((Context)this, string.taildrop_need_vpn));
      } else if (nodesx.size() == 1) {
         this.onNode((Map<String, ? extends Object>)CollectionsKt.first(nodesx));
      } else {
         Iterable $this$map_7 = nodesx;
         int $i$f$map_7_85 = 0;
         var destination_8 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_7, 10));
         int $i$f$mapTo_8_168 = 0;

         for (Object item_8 : $this$map_7) {
            Map var32 = (Map)item_8;
            int $i$a$_map_TaildropShareActivity$onSnapshot$labels$1_9_170_0 = 0;
            var10000 = (List)var32.get("tag");
            if (var10000 == null) {
               var10000 = "";
            }

            destination_8.add(String.valueOf(var10000));
         }

         var var20 = (Collection & List)destination_8;
         int $i$f$toTypedArray_10_85 = 0;
         String[] labels = var20.toArray(new String[0]);
         this.dialog()
            .setTitle(L10n.INSTANCE.str((Context)this, string.taildrop_choose_node))
            .setItems(labels, (p0, p1, p2) -> TaildropShareActivity.onSnapshot$lambda$3(this, p0, p1, p2))
            .show();
      }
   }

   private final void onNode(Map<String, ? extends Object> node) {
      if (Intrinsics.areEqual(node.get("can_share_files"), false)) {
         this.message(L10n.INSTANCE.str((Context)this, string.taildrop_sharing_off));
      } else {
         Object var10000 = node.get("tag");
         if (var10000 == null) {
            var10000 = "";
         }

         String tag = String.valueOf(var10000);
         List peers = Companion.taildropTargets(node);
         if (peers.isEmpty()) {
            this.message(L10n.INSTANCE.str((Context)this, string.taildrop_no_devices));
         } else {
            Iterable $this$map_1 = peers;
            int $i$f$map_1_105 = 0;
            var destination_2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_1, 10));
            int $i$f$mapTo_2_174 = 0;

            for (Object item_2 : $this$map_1) {
               Map var12 = (Map)item_2;
               int $i$a$_map_TaildropShareActivity$onNode$labels$1_3_176_0 = 0;
               var10000 = var12.get("host_name");
               if (var10000 == null) {
                  var10000 = "";
               }

               destination_2.add(String.valueOf(var10000));
            }

            var var15 = (Collection & List)destination_2;
            $i$f$map_1_105 = 0;
            String[] labels = var15.toArray(new String[0]);
            this.dialog().setTitle(L10n.INSTANCE.str((Context)this, string.taildrop_send_to)).setItems(labels, (p0, p1, p2, p3) -> TaildropShareActivity.onNode$lambda$1(this, p0, p1, p2, p3)).show();
         }
      }
   }

   private final void onPeer(String tag, Map<String, ? extends Object> peer) {
      List items = Taildrop.INSTANCE.openUris((Context)this, this.uris);
      if (items.isEmpty()) {
         this.message(L10n.INSTANCE.str((Context)this, string.taildrop_reason_cant_read));
      } else {
         Taildrop var10000 = Taildrop.INSTANCE;
         Context var10001 = (Context)this;
         Object var10003 = peer.get("stable_id");
         if (var10003 == null) {
            var10003 = "";
         }

         var10003 = String.valueOf(var10003);
         Object var10004 = peer.get("host_name");
         if (var10004 == null) {
            var10004 = "";
         }

         boolean ok = Taildrop.send$default(var10000, var10001, tag, (String)var10003, String.valueOf(var10004), items, false, null, 96, null);
         if (!ok) {
            this.message(L10n.INSTANCE.str((Context)this, string.taildrop_need_vpn));
         } else {
            this.finish();
         }
      }
   }

   private final Builder dialog() {
      Builder var10000 = new Builder((Context)this, 16974545).setOnCancelListener((p0) -> TaildropShareActivity.dialog$lambda$0(this, p0));
      Intrinsics.checkNotNullExpressionValue(var10000, "setOnCancelListener(...)");
      return var10000;
   }

   private final void message(String text) {
      this.dialog()
         .setTitle(L10n.INSTANCE.str((Context)this, string.taildrop_share_label))
         .setMessage(text)
         .setPositiveButton(L10n.INSTANCE.str((Context)this, string.taildrop_close), (p0, p1) -> TaildropShareActivity.message$lambda$0(this, p0, p1))
         .show();
   }

   private final void toast(String text) {
      Toast.makeText(this.getApplicationContext(), text, 0).show();
   }

   private static final void onCreate$lambda$0$2(TaildropShareActivity this$0, List $snapshot, Set $off) {
      if (!this$0.isFinishing()) {
         this$0.onSnapshot($snapshot, $off);
      }
   }

   private static final void onCreate$lambda$0(TaildropShareActivity this$0, ServiceCommandClient $cc) {
      Object var4;
      try {
         int $i$a$_runCatching_TaildropShareActivity$onCreate$1$snapshot$1_1_47_0 = 0;
         var4 = KotlinResult.ok($cc.tailscaleSnapshot(4000L));
      } catch (Throwable var8) {
         var4 = KotlinResult.ok(ResultKt.createFailure(var8));
      }

      List snapshot = (List)(KotlinResult.isFailure(var4) ? null : var4);

      Object var10;
      try {
         int $i$a$_runCatching_TaildropShareActivity$onCreate$1$off$1_2_49_0 = 0;
         var10 = KotlinResult.ok(Taildrop.INSTANCE.taildropOffTags$app_debug(ConfigManager.INSTANCE.load()));
      } catch (Throwable var7) {
         var10 = KotlinResult.ok(ResultKt.createFailure(var7));
      }

      Set var11 = SetsKt.emptySet();
      Set off = (Set)(KotlinResult.isFailure(var10) ? var11 : var10);
      this$0.runOnUiThread(() -> TaildropShareActivity.onCreate$lambda$0$2(this, $snapshot, $off));
   }

   private static final void onSnapshot$lambda$3(TaildropShareActivity this$0, List $nodes, DialogInterface var2, int which) {
      this$0.onNode((Map<String, ? extends Object>)$nodes.get(which));
   }

   private static final void onNode$lambda$1(TaildropShareActivity this$0, String $tag, List $peers, DialogInterface var3, int which) {
      this$0.onPeer($tag, (Map<String, ? extends Object>)$peers.get(which));
   }

   private static final void dialog$lambda$0(TaildropShareActivity this$0, DialogInterface it) {
      this$0.finish();
   }

   private static final void message$lambda$0(TaildropShareActivity this$0, DialogInterface var1, int var2) {
      this$0.finish();
   }

      @SourceDebugExtension({"SMAP\nTaildropShareActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaildropShareActivity.kt\ncom/leadaxe/lxbox/vpn/TaildropShareActivity$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,160:1\n1391#2:161\n1480#2,5:162\n777#2:167\n873#2,2:168\n1068#2:170\n*S KotlinDebug\n*F\n+ 1 TaildropShareActivity.kt\ncom/leadaxe/lxbox/vpn/TaildropShareActivity$Companion\n*L\n151#1:161\n151#1:162,5\n152#1:167\n152#1:168,2\n156#1:170\n*E\n"})
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final List<Map<String, Object>> taildropTargets(@NotNull Map<String, ? extends Object> node) {
         Intrinsics.checkNotNullParameter(node, "node");
         Object var4 = node.get("user_groups");
         List var10000 = var4 instanceof List ? (List)var4 : null;
         if ((var4 instanceof List ? (List)var4 : null) == null) {
            return CollectionsKt.emptyList();
         } else {
            List groups = var10000;
            Iterable $this$flatMap_1 = groups;
            int $i$f$flatMap_1_151 = 0;
            var destination_2 = new ArrayList();
            int $i$f$flatMapTo_2_161 = 0;

            for (Object element_2 : $this$flatMap_1) {
               Map it_3 = (Map)element_2;
               int $i$a$_flatMap_TaildropShareActivity$Companion$taildropTargets$1_3_163_0 = 0;
               Object var12 = it_3.get("peers");
               var10000 = var12 instanceof List ? (List)var12 : null;
               if ((var12 instanceof List ? (List)var12 : null) == null) {
                  var10000 = CollectionsKt.emptyList();
               }

               Iterable list_2 = var10000;
               CollectionsKt.addAll(destination_2, list_2);
            }

            $this$flatMap_1 = (Iterable & List)destination_2;
            int $i$f$filter_4_152 = 0;
            destination_2 = new ArrayList();
            $i$f$flatMapTo_2_161 = 0;

            for (Object element_5 : $this$flatMap_1) {
               Map it_6 = (Map)element_5;
               int $i$a$_filter_TaildropShareActivity$Companion$taildropTargets$2_6_168_0 = 0;
               if (Intrinsics.areEqual(it_6.get("online"), true)
                  && Intrinsics.areEqual(it_6.get("can_receive_files"), true)
                  && !Intrinsics.areEqual(it_6.get("sharee_node"), true)) {
                  destination_2.add(element_5);
               }
            }

            $this$flatMap_1 = (Iterable & List)destination_2;
            int $i$f$sortedBy_7_156 = 0;
            return CollectionsKt.sortedWith($this$flatMap_1, new TaildropShareActivity$Companion$taildropTargets$$inlined$sortedBy$1());
         }
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }
}
