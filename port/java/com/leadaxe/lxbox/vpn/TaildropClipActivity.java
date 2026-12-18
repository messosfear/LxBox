package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.Activity;
import android.app.AlertDialog.Builder;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.TextUtils.TruncateAt;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.LinearLayout.LayoutParams;
import com.leadaxe.lxbox.R.string;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nTaildropClipActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaildropClipActivity.kt\ncom/leadaxe/lxbox/vpn/TaildropClipActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,456:1\n1#2:457\n296#3,2:458\n296#3,2:460\n1586#3:462\n1661#3,3:463\n1586#3:466\n1661#3,3:467\n37#4,2:470\n*S KotlinDebug\n*F\n+ 1 TaildropClipActivity.kt\ncom/leadaxe/lxbox/vpn/TaildropClipActivity\n*L\n194#1:458,2\n197#1:460,2\n208#1:462\n208#1:463,3\n217#1:466\n217#1:467,3\n217#1:470,2\n*E\n"})
public final class TaildropClipActivity extends Activity {
   @NotNull
   public static final TaildropClipActivity.Companion Companion = new TaildropClipActivity.Companion(null);
   private TextView toView;
   private LinearLayout feedBox;
   private ScrollView scroll;
   private TextView reasonView;
   private EditText input;
   private TextView sendView;
   private Button openButton;
   @NotNull
   private final Handler handler = new Handler(Looper.getMainLooper());
   private boolean readClipOnFocus;
   @Nullable
   private TaildropServiceFiles.Spec spec;
   @Nullable
   private ClipTargets targets;
   @Nullable
   private ClipTarget selected;
   private boolean refreshing;
   @NotNull
   private final Runnable feedListener = () -> TaildropClipActivity.feedListener$lambda$0(this);
   @NotNull
   private final Runnable periodic = new Runnable() {
      @Override
      public void run() {
         TaildropClipActivity.this.refreshTargets();
         TaildropClipActivity.this.handler.postDelayed(this, 10000L);
      }
   };
   @NotNull
   public static final String EXTRA_TEXT = "clip_text";
   private static final long SNAPSHOT_TIMEOUT_MS = 4000L;
   private static final long REFRESH_MS = 10000L;

   private final boolean getNight() {
      return (this.getResources().getConfiguration().uiMode & 48) == 32;
   }

   protected void onCreate(@Nullable Bundle savedInstanceState) {
      super.onCreate(savedInstanceState);
      this.spec = TaildropServiceFiles.INSTANCE.spec((Context)this);
      this.setContentView(this.buildContent());
      this.getWindow().setGravity(80);
      this.getWindow().setLayout(-1, (int)(this.getResources().getDisplayMetrics().heightPixels * 0.5));
      this.getWindow().setSoftInputMode(18);
      this.setFinishOnTouchOutside(true);
      this.handleIntent(this.getIntent());
      this.updateHeader();
      this.updateControls();
   }

   protected void onNewIntent(@NotNull Intent intent) {
      Intrinsics.checkNotNullParameter(intent, "intent");
      super.onNewIntent(intent);
      this.setIntent(intent);
      this.handleIntent(intent);
      if (this.hasWindowFocus() && this.readClipOnFocus) {
         this.readClipOnFocus = false;
         this.readClipboard();
      }
   }

   private final void handleIntent(Intent intent) {
      String var10000;
      label26: {
         if (intent != null) {
            var10000 = intent.getStringExtra("clip_text");
            if (var10000 != null) {
               break label26;
            }
         }

         if (intent != null) {
            CharSequence var3 = intent.getCharSequenceExtra("android.intent.extra.PROCESS_TEXT");
            if (var3 != null) {
               var10000 = var3.toString();
               break label26;
            }
         }

         var10000 = null;
      }

      String given = var10000;
      if (given != null) {
         this.readClipOnFocus = false;
         this.setInput(given);
      } else {
         this.readClipOnFocus = true;
      }
   }

   protected void onResume() {
      super.onResume();
      TaildropClip.INSTANCE.addListener(this.feedListener);
      this.renderFeed();
      this.handler.removeCallbacks(this.periodic);
      this.handler.post(this.periodic);
   }

   protected void onPause() {
      TaildropClip.INSTANCE.removeListener(this.feedListener);
      this.handler.removeCallbacks(this.periodic);
      super.onPause();
   }

   public void onWindowFocusChanged(boolean hasFocus) {
      super.onWindowFocusChanged(hasFocus);
      if (hasFocus && this.readClipOnFocus) {
         this.readClipOnFocus = false;
         this.readClipboard();
      }
   }

   private final void readClipboard() {
      TaildropClipActivity var2 = this;

      Object $this$readClipboard_u24lambda_u240_1;
      try {
         $this$readClipboard_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_TaildropClipActivity$readClipboard$text$1_1_155_0 = 0;
         Object var10000 = $this$readClipboard_u24lambda_u240_1.getSystemService("clipboard");
         Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.content.ClipboardManager");
         ClipboardManager cm_1 = (ClipboardManager)var10000;
         ClipData clip_1 = cm_1.getPrimaryClip();
         if (clip_1 != null && clip_1.getItemCount() != 0 && clip_1.getDescription().hasMimeType("text/*")) {
            var10000 = clip_1.getItemAt(0).getText();
            var10000 = var10000 != null ? var10000.toString() : null;
         } else {
            var10000 = null;
         }

         $this$readClipboard_u24lambda_u240_1 = (TaildropClipActivity)KotlinResult.ok(var10000);
      } catch (Throwable var7) {
         $this$readClipboard_u24lambda_u240_1 = (TaildropClipActivity)KotlinResult.ok(ResultKt.createFailure(var7));
      }

      String text = (String)(KotlinResult.isFailure($this$readClipboard_u24lambda_u240_1) ? null : $this$readClipboard_u24lambda_u240_1);
      String var10001 = text;
      if (text == null) {
         var10001 = "";
      }

      this.setInput(var10001);
   }

   private final void setInput(String text) {
      EditText var10000 = this.input;
      if (this.input == null) {
         Intrinsics.throwUninitializedPropertyAccessException("input");
         var10000 = null;
      }

      var10000.setText(text);
      var10000 = this.input;
      if (this.input == null) {
         Intrinsics.throwUninitializedPropertyAccessException("input");
         var10000 = null;
      }

      EditText var10001 = this.input;
      if (this.input == null) {
         Intrinsics.throwUninitializedPropertyAccessException("input");
         var10001 = null;
      }

      var10000.setSelection(var10001.getText().length());
   }

   private final void refreshTargets() {
      if (!this.refreshing) {
         this.refreshing = true;
         new Thread(() -> TaildropClipActivity.refreshTargets$lambda$0(this)).start();
      }
   }

   private final void applyTargets(ClipTargets r) {
      this.targets = r;
      ClipTarget prev = this.selected;
      ClipTarget var19;
      if (prev != null) {
         ClipTarget p_1 = prev;
         int $i$a$_let_TaildropClipActivity$applyTargets$sel$1_1_194_0 = 0;
         Iterable $this$firstOrNull_2 = r.getAll();
         int $i$f$firstOrNull_2_194 = 0;
         Iterator var9 = $this$firstOrNull_2.iterator();

         while (true) {
            if (!var9.hasNext()) {
               var19 = null;
               break;
            }

            Object element_2 = var9.next();
            ClipTarget it_3 = (ClipTarget)element_2;
            int $i$a$_firstOrNull_TaildropClipActivity$applyTargets$sel$1$1_3_458_1 = 0;
            if (Intrinsics.areEqual(it_3.getTag(), p_1.getTag()) && Intrinsics.areEqual(it_3.getPeerId(), p_1.getPeerId())) {
               var19 = (ClipTarget)element_2;
               break;
            }
         }

         var19 = var19;
      } else {
         var19 = null;
      }

      ClipTarget sel = var19;
      if (sel == null) {
         Triple rem = TaildropClip.INSTANCE.remembered((Context)this);
         Iterable $this$firstOrNull_4 = r.getOnline();
         int $i$f$firstOrNull_4_197 = 0;
         Iterator var15 = $this$firstOrNull_4.iterator();

         while (true) {
            if (!var15.hasNext()) {
               var19 = null;
               break;
            }

            Object element_4 = var15.next();
            ClipTarget it_5 = (ClipTarget)element_4;
            int $i$a$_firstOrNull_TaildropClipActivity$applyTargets$1_5_460_0 = 0;
            if (rem != null && Intrinsics.areEqual(it_5.getTag(), rem.getFirst()) && Intrinsics.areEqual(it_5.getPeerId(), rem.getSecond())) {
               var19 = (ClipTarget)element_4;
               break;
            }
         }

         var19 = var19;
         if (var19 == null) {
            var19 = (ClipTarget)CollectionsKt.firstOrNull(r.getOnline());
         }

         sel = var19;
      }

      this.selected = sel;
      this.updateHeader();
      if (!Intrinsics.areEqual(prev != null ? prev.getTag() : null, sel != null ? sel.getTag() : null)
         || !Intrinsics.areEqual(prev != null ? prev.getPeerId() : null, sel != null ? sel.getPeerId() : null)) {
         this.renderFeed();
      }

      this.updateControls();
   }

   private final String label(ClipTarget t) {
      List var10000 = this.targets != null ? this.targets.getOnline() : null;
      if (var10000 == null) {
         var10000 = CollectionsKt.emptyList();
      }

      Iterable var3 = var10000;
      int $i$f$map_1_208 = 0;
      var destination_2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));
      int $i$f$mapTo_2_462 = 0;

      for (Object item_2 : var3) {
         ClipTarget var10 = (ClipTarget)item_2;
         int $i$a$_map_TaildropClipActivity$label$multi$1_3_464_0 = 0;
         destination_2.add(var10.getTag());
      }

      boolean multi = CollectionsKt.distinct((Iterable & List)destination_2).size() > 1;
      return multi ? t.getName() + " · " + t.getTag() : t.getName();
   }

   private final void chooseTarget() {
      List var10000 = this.targets != null ? this.targets.getOnline() : null;
      if (var10000 == null) {
         var10000 = CollectionsKt.emptyList();
      }

      List list = var10000;
      if (!list.isEmpty()) {
         Builder var15 = new Builder((Context)this).setTitle(L10n.INSTANCE.str((Context)this, string.taildrop_send_to));
         Iterable var2 = list;
         Builder var11 = var15;
         int $i$f$map_1_217 = 0;
         var destination_2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));
         int $i$f$mapTo_2_466 = 0;

         for (Object item_2 : var2) {
            ClipTarget var9 = (ClipTarget)item_2;
            int $i$a$_map_TaildropClipActivity$chooseTarget$1_3_468_0 = 0;
            destination_2.add(this.label(var9));
         }

         var var13 = (Collection & List)destination_2;
         $i$f$map_1_217 = 0;
         var11.setItems(var13.toArray(new String[0]), (p0, p1, p2, p3) -> TaildropClipActivity.chooseTarget$lambda$1(p0, p1, p2, p3)).show();
      }
   }

   private final String blockReason(String text) {
      if (this.targets == null) {
         return null;
      } else {
         ClipTargets r = this.targets;
         Integer sel = r.getBlock();
         if (sel != null) {
            int it_1 = sel.intValue();
            int $i$a$_let_TaildropClipActivity$blockReason$1_1_234_0 = 0;
            return L10n.INSTANCE.str((Context)this, it_1);
         } else if (this.selected == null) {
            return L10n.INSTANCE.str((Context)this, string.clip_no_devices);
         } else {
            ClipTarget selx = this.selected;
            if (!selx.getOnline()) {
               return L10n.INSTANCE.str((Context)this, string.clip_offline);
            } else if (StringsKt.isBlank(text)) {
               return null;
            } else if (this.spec == null) {
               return null;
            } else {
               TaildropServiceFiles.Spec s = this.spec;
               return TaildropClip.INSTANCE.bodySize(s, "clipboard", text) > s.getMaxBytes() ? L10n.INSTANCE.str((Context)this, string.clip_too_large) : null;
            }
         }
      }
   }

   private final void updateControls() {
      Object var9 = null;
      EditText var10000 = this.input;
      if (this.input == null) {
         Intrinsics.throwUninitializedPropertyAccessException("input");
         var10000 = null;
      }

      label105: {
         Editable var8 = var10000.getText();
         if (var8 != null) {
            var9 = var8.toString();
            if (var9 != null) {
               break label105;
            }
         }

         var9 = "";
      }

      String text = (String)var9;
      String reason = this.blockReason(text);
      TextView var10 = this.reasonView;
      if (this.reasonView == null) {
         Intrinsics.throwUninitializedPropertyAccessException("reasonView");
         var10 = null;
      }

      var10.setText(reason != null ? reason : "");
      TextView var11 = this.reasonView;
      if (this.reasonView == null) {
         Intrinsics.throwUninitializedPropertyAccessException("reasonView");
         var11 = null;
      }

      var11.setVisibility(reason == null ? 8 : 0);
      boolean can = this.targets != null && reason == null && !StringsKt.isBlank(text) && this.selected != null;
      TextView var12 = this.sendView;
      if (this.sendView == null) {
         Intrinsics.throwUninitializedPropertyAccessException("sendView");
         var12 = null;
      }

      var12.setEnabled(can);
      TextView var13 = this.sendView;
      if (this.sendView == null) {
         Intrinsics.throwUninitializedPropertyAccessException("sendView");
         var13 = null;
      }

      Set var18;
      label82: {
         var13.setAlpha(can ? 1.0F : 0.35F);
         if (this.spec != null) {
            Map var10002 = this.spec.getKinds();
            if (var10002 != null) {
               TaildropServiceFiles.Kind var17 = (TaildropServiceFiles.Kind)var10002.get("open_url");
               if (var17 != null) {
                  var18 = var17.getSchemes();
                  break label82;
               }
            }
         }

         var18 = null;
      }

      String url = TaildropServiceFiles.INSTANCE.singleUrl$app_debug(text, var18);
      Button var14 = this.openButton;
      if (this.openButton == null) {
         Intrinsics.throwUninitializedPropertyAccessException("openButton");
         var14 = null;
      }

      var14.setVisibility(url == null ? 8 : 0);
      Button var15 = this.openButton;
      if (this.openButton == null) {
         Intrinsics.throwUninitializedPropertyAccessException("openButton");
         var15 = null;
      }

      var15.setEnabled(can && url != null);
      if (this.selected != null) {
         ClipTarget it_1 = this.selected;
         int $i$a$_let_TaildropClipActivity$updateControls$1_1_256_0 = 0;
         Button var16 = this.openButton;
         if (this.openButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("openButton");
            var16 = null;
         }

         L10n var10001 = L10n.INSTANCE;
         Context var19 = (Context)this;
         int var10003 = string.clip_open_on;
         Object[] var7 = new Object[]{it_1.getName()};
         var16.setText(var10001.str(var19, var10003, var7));
      }
   }

   private final void send(String kind) {
      Object var6 = null;
      if (this.selected != null) {
         ClipTarget t = this.selected;
         EditText var10000 = this.input;
         if (this.input == null) {
            Intrinsics.throwUninitializedPropertyAccessException("input");
            var10000 = null;
         }

         label44: {
            Editable var5 = var10000.getText();
            if (var5 != null) {
               var6 = var5.toString();
               if (var6 != null) {
                  break label44;
               }
            }

            var6 = "";
         }

         String text = (String)var6;
         if (!StringsKt.isBlank(text) && this.blockReason(text) == null) {
            String var7;
            if (Intrinsics.areEqual(kind, "open_url")) {
               Set var10;
               label34: {
                  if (this.spec != null) {
                     Map var10002 = this.spec.getKinds();
                     if (var10002 != null) {
                        TaildropServiceFiles.Kind var9 = (TaildropServiceFiles.Kind)var10002.get("open_url");
                        if (var9 != null) {
                           var10 = var9.getSchemes();
                           break label34;
                        }
                     }
                  }

                  var10 = null;
               }

               var7 = TaildropServiceFiles.INSTANCE.singleUrl$app_debug(text, var10);
               if (var7 == null) {
                  return;
               }
            } else {
               var7 = text;
            }

            String value = var7;
            TaildropClip.INSTANCE.send((Context)this, t, kind, value);
            var10000 = this.input;
            if (this.input == null) {
               Intrinsics.throwUninitializedPropertyAccessException("input");
               var10000 = null;
            }

            var10000.setText("");
         }
      }
   }

   private final void renderFeed() {
      if (this.feedBox != null) {
         LinearLayout var10000 = this.feedBox;
         if (this.feedBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedBox");
            var10000 = null;
         }

         var10000.removeAllViews();
         if (this.selected != null) {
            ClipTarget t = this.selected;

            for (ClipMessage m : TaildropClip.INSTANCE.getFeeds().messages(t.getTag(), t.getPeerId())) {
               var10000 = this.feedBox;
               if (this.feedBox == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("feedBox");
                  var10000 = null;
               }

               var10000.addView(this.bubble(m));
            }

            ScrollView var5 = this.scroll;
            if (this.scroll == null) {
               Intrinsics.throwUninitializedPropertyAccessException("scroll");
               var5 = null;
            }

            var5.post(() -> TaildropClipActivity.renderFeed$lambda$0(this));
         }
      }
   }

   private final View bubble(ClipMessage m) {
      LinearLayout body = new LinearLayout((Context)this);
      int $i$a$_apply_TaildropClipActivity$bubble$box$1_1_283_0 = 0;
      body.setOrientation(1);
      body.setGravity(m.getOut() ? 8388613 : 8388611);
      body.setPadding(0, this.dp(4), 0, this.dp(4));
      TextView time = new TextView((Context)this);
      int $i$a$_apply_TaildropClipActivity$bubble$body$1_2_288_0 = 0;
      time.setText(m.getText());
      time.setTextColor(this.textColor());
      time.setTextSize(2, 15.0F);
      time.setPadding(this.dp(12), this.dp(8), this.dp(12), this.dp(8));
      time.setMaxWidth((int)(time.getResources().getDisplayMetrics().widthPixels * 0.78));
      time.setMaxLines(12);
      time.setEllipsize(TruncateAt.END);
      GradientDrawable var7 = new GradientDrawable();
      int $i$a$_apply_TaildropClipActivity$bubble$body$1$1_3_296_2 = 0;
      var7.setCornerRadius(this.dp(14));
      var7.setColor(this.bubbleColor(m.getOut()));
      time.setBackground((Drawable)var7);
      time.setOnClickListener((p0, p1, p2) -> TaildropClipActivity.bubble$lambda$1$1(p0, p1, p2));
      View var10001 = (View)time;
      LayoutParams var14 = new LayoutParams(-2, -2);
      View var12 = var10001;
      $i$a$_apply_TaildropClipActivity$bubble$body$1_2_288_0 = 0;
      var14.gravity = m.getOut() ? 8388613 : 8388611;
      Unit var13 = Unit.INSTANCE;
      body.addView(var12, (android.view.ViewGroup.LayoutParams)var14);
      String timex = DateFormat.getTimeInstance(3).format(new Date(m.getAtMs()));
      StringBuilder var18 = new StringBuilder();
      int $i$a$_buildString_TaildropClipActivity$bubble$meta$1_5_306_0 = 0;
      if (Intrinsics.areEqual(m.getKind(), "open_url")) {
         var18.append("\ud83d\udd17 ");
      }

      var18.append(timex);
      if (m.getOut() && Intrinsics.areEqual(m.getStatus(), "sent")) {
         var18.append(" ✓");
      }

      String meta = var18.toString();
      body.addView((View)this.small(meta, this.secondaryColor()), (android.view.ViewGroup.LayoutParams)this.wrap(m.getOut()));
      if (m.getOut() && Intrinsics.areEqual(m.getStatus(), "error")) {
         CharSequence var19 = m.getError();
         if (var19 != null && var19.length() != 0) {
            body.addView((View)this.small(m.getError(), this.errorColor()), (android.view.ViewGroup.LayoutParams)this.wrap(m.getOut()));
         }
      }

      return (View)body;
   }

   private final void copy(String text) {
      TaildropClipActivity var2 = this;

      try {
         TaildropClipActivity $this$copy_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_TaildropClipActivity$copy$1_1_319_0 = 0;
         Object var10000 = $this$copy_u24lambda_u240_1.getSystemService("clipboard");
         Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.content.ClipboardManager");
         ClipboardManager cm_1 = (ClipboardManager)var10000;
         cm_1.setPrimaryClip(ClipData.newPlainText("Taildrop", text));
         Toast.makeText($this$copy_u24lambda_u240_1.getApplicationContext(), L10n.INSTANCE.str((Context)$this$copy_u24lambda_u240_1, string.clip_copied), 0)
            .show();
         Object var8 = KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var6) {
         Object var3 = KotlinResult.ok(ResultKt.createFailure(var6));
      }
   }

   private final View buildContent() {
      LinearLayout header = new LinearLayout((Context)this);
      int $i$a$_apply_TaildropClipActivity$buildContent$root$1_1_329_0 = 0;
      header.setOrientation(1);
      header.setPadding(this.dp(12), this.dp(8), this.dp(12), this.dp(12));
      header.setFocusableInTouchMode(true);
      LinearLayout row = new LinearLayout((Context)this);
      int $i$a$_apply_TaildropClipActivity$buildContent$header$1_2_335_0 = 0;
      row.setOrientation(0);
      row.setGravity(16);
      row.addView((View)icon$default(this, "\ud83d\udccb", null, null, 4, null));
      TextView var9 = new TextView((Context)this);
      $i$a$_apply_TaildropClipActivity$buildContent$header$1_2_335_0 = 0;
      var9.setTextColor(this.textColor());
      var9.setTextSize(2, 16.0F);
      var9.setPadding(this.dp(8), this.dp(10), this.dp(8), this.dp(10));
      var9.setMaxLines(1);
      var9.setEllipsize(TruncateAt.END);
      var9.setOnClickListener((p0) -> TaildropClipActivity.buildContent$lambda$2$0(this, p0));
      this.toView = var9;
      TextView var10001 = this.toView;
      if (this.toView == null) {
         Intrinsics.throwUninitializedPropertyAccessException("toView");
         var10001 = null;
      }

      row.addView((View)var10001, (android.view.ViewGroup.LayoutParams)(new LayoutParams(0, -2, 1.0F)));
      row.addView((View)this.icon("⋮", string.clip_more, (p0) -> TaildropClipActivity.buildContent$lambda$3(this, p0)));
      row.addView((View)this.icon("✕", string.taildrop_close, (p0) -> TaildropClipActivity.buildContent$lambda$4(this, p0)));
      header.addView((View)row);
      ScrollView var10 = new ScrollView((Context)this);
      $i$a$_apply_TaildropClipActivity$buildContent$header$1_2_335_0 = 0;
      var10.setFillViewport(true);
      this.scroll = var10;
      row = new LinearLayout((Context)this);
      $i$a$_apply_TaildropClipActivity$buildContent$header$1_2_335_0 = 0;
      row.setOrientation(1);
      row.setPadding(0, this.dp(4), 0, this.dp(4));
      this.feedBox = row;
      ScrollView var10000 = this.scroll;
      if (this.scroll == null) {
         Intrinsics.throwUninitializedPropertyAccessException("scroll");
         var10000 = null;
      }

      LinearLayout var25 = this.feedBox;
      if (this.feedBox == null) {
         Intrinsics.throwUninitializedPropertyAccessException("feedBox");
         var25 = null;
      }

      var10000.addView((View)var25);
      ScrollView var26 = this.scroll;
      if (this.scroll == null) {
         Intrinsics.throwUninitializedPropertyAccessException("scroll");
         var26 = null;
      }

      header.addView((View)var26, (android.view.ViewGroup.LayoutParams)(new LayoutParams(-1, 0, 1.0F)));
      TextView var12 = this.small("", this.secondaryColor());
      $i$a$_apply_TaildropClipActivity$buildContent$header$1_2_335_0 = 0;
      var12.setPadding(this.dp(4), this.dp(4), this.dp(4), this.dp(4));
      var12.setVisibility(8);
      this.reasonView = var12;
      var10001 = this.reasonView;
      if (this.reasonView == null) {
         Intrinsics.throwUninitializedPropertyAccessException("reasonView");
         var10001 = null;
      }

      header.addView((View)var10001);
      LinearLayout var14 = new LinearLayout((Context)this);
      int $i$a$_apply_TaildropClipActivity$buildContent$row$1_7_367_0 = 0;
      var14.setOrientation(0);
      var14.setGravity(16);
      EditText var15 = new EditText((Context)this);
      $i$a$_apply_TaildropClipActivity$buildContent$row$1_7_367_0 = 0;
      var15.setHint(L10n.INSTANCE.str((Context)this, string.clip_hint));
      var15.setInputType(131073);
      var15.setMaxLines(5);
      var15.setTextSize(2, 15.0F);
      var15.addTextChangedListener(new TextWatcher() {
         public void beforeTextChanged(CharSequence s, int start, int count, int after) {
         }

         public void onTextChanged(CharSequence s, int start, int before, int count) {
         }

         public void afterTextChanged(Editable s) {
            if (TaildropClipActivity.this.openButton != null) {
               TaildropClipActivity.this.updateControls();
            }
         }
      });
      this.input = var15;
      EditText var28 = this.input;
      if (this.input == null) {
         Intrinsics.throwUninitializedPropertyAccessException("input");
         var28 = null;
      }

      var14.addView((View)var28, (android.view.ViewGroup.LayoutParams)(new LayoutParams(0, -2, 1.0F)));
      TextView var16 = this.icon("➤", string.clip_send, (p0) -> TaildropClipActivity.buildContent$lambda$10(this, p0));
      $i$a$_apply_TaildropClipActivity$buildContent$row$1_7_367_0 = 0;
      var16.setTextSize(2, 24.0F);
      this.sendView = var16;
      var10001 = this.sendView;
      if (this.sendView == null) {
         Intrinsics.throwUninitializedPropertyAccessException("sendView");
         var10001 = null;
      }

      var14.addView((View)var10001);
      header.addView((View)var14);
      Button var17 = new Button((Context)this);
      $i$a$_apply_TaildropClipActivity$buildContent$row$1_7_367_0 = 0;
      var17.setAllCaps(false);
      var17.setVisibility(8);
      var17.setOnClickListener((p0) -> TaildropClipActivity.buildContent$lambda$12$0(this, p0));
      this.openButton = var17;
      Button var30 = this.openButton;
      if (this.openButton == null) {
         Intrinsics.throwUninitializedPropertyAccessException("openButton");
         var30 = null;
      }

      header.addView((View)var30, (android.view.ViewGroup.LayoutParams)(new LayoutParams(-2, -2)));
      return (View)header;
   }

   private final void updateHeader() {
      String var10000;
      label15: {
         if (this.selected != null) {
            ClipTarget it_1 = this.selected;
            int $i$a$_let_TaildropClipActivity$updateHeader$name$1_1_403_0 = 0;
            var10000 = this.label(it_1);
            if (var10000 != null) {
               break label15;
            }
         }

         var10000 = "—";
      }

      String name = var10000;
      TextView var5 = this.toView;
      if (this.toView == null) {
         Intrinsics.throwUninitializedPropertyAccessException("toView");
         var5 = null;
      }

      L10n var10001 = L10n.INSTANCE;
      Context var10002 = (Context)this;
      int var10003 = string.clip_to;
      Object[] var2 = new Object[]{name};
      var5.setText(var10001.str(var10002, var10003, var2));
   }

   private final void showMenu(View anchor) {
      if (this.selected != null) {
         ClipTarget t = this.selected;
         PopupMenu var3 = new PopupMenu((Context)this, anchor);
         int $i$a$_apply_TaildropClipActivity$showMenu$1_1_409_0 = 0;
         var3.getMenu().add(L10n.INSTANCE.str((Context)this, string.clip_clear));
         var3.setOnMenuItemClickListener((p0, p1) -> TaildropClipActivity.showMenu$lambda$0$0(p0, p1));
         var3.show();
      }
   }

   private final TextView icon(String glyph, Integer description, Function1<? super View, Unit> onClick) {
      TextView var4 = new TextView((Context)this);
      int $i$a$_apply_TaildropClipActivity$icon$1_1_419_0 = 0;
      var4.setText(glyph);
      var4.setTextColor(this.textColor());
      var4.setTextSize(2, 20.0F);
      var4.setGravity(17);
      var4.setMinWidth(this.dp(44));
      var4.setMinHeight(this.dp(44));
      if (description != null) {
         var4.setContentDescription(L10n.INSTANCE.str((Context)this, description));
      }

      if (onClick != null) {
         var4.setOnClickListener((p0, p1) -> TaildropClipActivity.icon$lambda$0$0(p0, p1));
      }

      return var4;
   }

   // $VF: synthetic method
   static TextView icon$default(TaildropClipActivity var0, String var1, Integer var2, Function1 var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = null;
      }

      return var0.icon(var1, var2, var3);
   }

   private final TextView small(String text, int color) {
      TextView var3 = new TextView((Context)this);
      int $i$a$_apply_TaildropClipActivity$small$1_1_430_0 = 0;
      var3.setText(text);
      var3.setTextColor(color);
      var3.setTextSize(2, 12.0F);
      var3.setPadding(this.dp(6), this.dp(2), this.dp(6), 0);
      return var3;
   }

   private final LayoutParams wrap(boolean end) {
      LayoutParams var2 = new LayoutParams(-2, -2);
      int $i$a$_apply_TaildropClipActivity$wrap$1_1_439_0 = 0;
      var2.gravity = end ? 8388613 : 8388611;
      return var2;
   }

   private final int dp(int v) {
      return (int)(v * this.getResources().getDisplayMetrics().density);
   }

   private final int textColor() {
      return this.getNight() ? Color.parseColor("#E6FFFFFF") : Color.parseColor("#DE000000");
   }

   private final int secondaryColor() {
      return this.getNight() ? Color.parseColor("#99FFFFFF") : Color.parseColor("#8A000000");
   }

   private final int errorColor() {
      return this.getNight() ? Color.parseColor("#FF8A80") : Color.parseColor("#C62828");
   }

   private final int bubbleColor(boolean out) {
      return out && this.getNight()
         ? Color.parseColor("#2D4A6B")
         : (out ? Color.parseColor("#D6E8FF") : (this.getNight() ? Color.parseColor("#3A3A3C") : Color.parseColor("#EEEEEE")));
   }

   private static final void feedListener$lambda$0(TaildropClipActivity this$0) {
      this$0.renderFeed();
   }

   private static final void refreshTargets$lambda$0$2(TaildropClipActivity this$0, ClipTargets $r) {
      this$0.refreshing = false;
      if (!this$0.isFinishing()) {
         this$0.applyTargets($r);
      }
   }

   private static final void refreshTargets$lambda$0(TaildropClipActivity this$0) {
      ServiceCommandClient cc = CoreSession.INSTANCE.getClient();
      ClipTargets var10000;
      if (TunnelState.INSTANCE.getStatus() == VpnStatus.Started && cc != null) {
         Object var5;
         try {
            int $i$a$_runCatching_TaildropClipActivity$refreshTargets$1$r$snapshot$1_1_179_0 = 0;
            var5 = KotlinResult.ok(cc.tailscaleSnapshot(4000L));
         } catch (Throwable var9) {
            var5 = KotlinResult.ok(ResultKt.createFailure(var9));
         }

         List snapshot = (List)(KotlinResult.isFailure(var5) ? null : var5);

         Object var11;
         try {
            int $i$a$_runCatching_TaildropClipActivity$refreshTargets$1$r$off$1_2_180_0 = 0;
            var11 = KotlinResult.ok(Taildrop.INSTANCE.taildropOffTags$app_debug(ConfigManager.INSTANCE.load()));
         } catch (Throwable var8) {
            var11 = KotlinResult.ok(ResultKt.createFailure(var8));
         }

         Set var12 = SetsKt.emptySet();
         Set off = (Set)(KotlinResult.isFailure(var11) ? var12 : var11);
         var10000 = TaildropClip.INSTANCE.targets(snapshot, off);
      } else {
         var10000 = TaildropClip.INSTANCE.targets(null, SetsKt.emptySet());
      }

      ClipTargets r = var10000;
      this$0.runOnUiThread(() -> TaildropClipActivity.refreshTargets$lambda$0$2(this, $r));
   }

   private static final void chooseTarget$lambda$1(List $list, TaildropClipActivity this$0, DialogInterface var2, int which) {
      ClipTarget t = (ClipTarget)$list.get(which);
      this$0.selected = t;
      TaildropClip.INSTANCE.remember((Context)this$0, t);
      this$0.updateHeader();
      this$0.renderFeed();
      this$0.updateControls();
   }

   private static final void renderFeed$lambda$0(TaildropClipActivity this$0) {
      ScrollView var10000 = this$0.scroll;
      if (this$0.scroll == null) {
         Intrinsics.throwUninitializedPropertyAccessException("scroll");
         var10000 = null;
      }

      var10000.fullScroll(130);
   }

   private static final void bubble$lambda$1$1(TaildropClipActivity this$0, ClipMessage $m, View it) {
      this$0.copy($m.getText());
   }

   private static final void buildContent$lambda$2$0(TaildropClipActivity this$0, View it) {
      this$0.chooseTarget();
   }

   private static final void buildContent$lambda$12$0(TaildropClipActivity this$0, View it) {
      this$0.send("open_url");
   }

   private static final Unit buildContent$lambda$3(TaildropClipActivity this$0, View v) {
      Intrinsics.checkNotNullParameter(v, "v");
      this$0.showMenu(v);
      return Unit.INSTANCE;
   }

   private static final Unit buildContent$lambda$4(TaildropClipActivity this$0, View it) {
      Intrinsics.checkNotNullParameter(it, "it");
      this$0.finish();
      return Unit.INSTANCE;
   }

   private static final Unit buildContent$lambda$10(TaildropClipActivity this$0, View it) {
      Intrinsics.checkNotNullParameter(it, "it");
      this$0.send("clipboard");
      return Unit.INSTANCE;
   }

   private static final boolean showMenu$lambda$0$0(ClipTarget $t, MenuItem it) {
      TaildropClip.INSTANCE.clear($t.getTag(), $t.getPeerId());
      return true;
   }

   private static final void icon$lambda$0$0(Function1 $onClick, View it) {
      Intrinsics.checkNotNull(it);
      $onClick.invoke(it);
   }

      public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Intent intent(@NotNull Context ctx) {
         Intrinsics.checkNotNullParameter(ctx, "ctx");
         Intent var10000 = new Intent(ctx, TaildropClipActivity.class).addFlags(268435456);
         Intrinsics.checkNotNullExpressionValue(var10000, "addFlags(...)");
         return var10000;
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }
}
