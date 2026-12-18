package com.leadaxe.lxbox.automation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.LinearLayout.LayoutParams;
import com.leadaxe.lxbox.R.string;
import com.leadaxe.lxbox.vpn.L10n;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nLocaleConditionEditActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocaleConditionEditActivity.kt\ncom/leadaxe/lxbox/automation/LocaleConditionEditActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1924#2,3:129\n363#2,7:133\n1#3:132\n*S KotlinDebug\n*F\n+ 1 LocaleConditionEditActivity.kt\ncom/leadaxe/lxbox/automation/LocaleConditionEditActivity\n*L\n53#1:129,3\n101#1:133,7\n*E\n"})
public final class LocaleConditionEditActivity extends Activity {
   @NotNull
   private final List<Triple<String, Integer, Boolean>> checks;
   private RadioGroup radioGroup;
   private EditText valueInput;
   private TextView valueLabel;

   public LocaleConditionEditActivity() {
      Triple[] var1 = new Triple[]{
         new Triple("vpn-up", string.automation_check_vpn_up, false),
         new Triple("active-node", string.automation_check_active_node, true),
         new Triple("active-group", string.automation_check_active_group, true)
      };
      this.checks = CollectionsKt.listOf(var1);
   }

   protected void onCreate(@Nullable Bundle savedInstanceState) {
      super.onCreate(savedInstanceState);
      this.setTitle(L10n.INSTANCE.str((Context)this, string.app_name));
      int pad = (int)(16 * this.getResources().getDisplayMetrics().density);
      LinearLayout save = new LinearLayout((Context)this);
      int $i$a$_apply_LocaleConditionEditActivity$onCreate$content$1_1_41_0 = 0;
      save.setOrientation(1);
      save.setPadding(pad, pad, pad, pad);
      TextView var21 = new TextView((Context)this);
      $i$a$_apply_LocaleConditionEditActivity$onCreate$content$1_1_41_0 = 0;
      var21.setText(L10n.INSTANCE.str((Context)this, string.automation_condition_prompt));
      var21.setPadding(0, 0, 0, pad / 2);
      save.addView((View)var21);
      this.radioGroup = new RadioGroup((Context)this);
      Iterable $this$forEachIndexed_3 = this.checks;
      int $i$f$forEachIndexed_3_53 = 0;
      $i$a$_apply_LocaleConditionEditActivity$onCreate$content$1_1_41_0 = 0;

      for (Object item_3 : $this$forEachIndexed_3) {
         int var9 = $i$a$_apply_LocaleConditionEditActivity$onCreate$content$1_1_41_0++;
         if (var9 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         Triple var10 = (Triple)item_3;
         int $i$a$_forEachIndexed_LocaleConditionEditActivity$onCreate$2_4_130_0 = 0;
         int labelRes_4 = ((Number)var10.component2()).intValue();
         RadioGroup var36 = this.radioGroup;
         if (this.radioGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioGroup");
            var36 = null;
         }

         RadioButton var14 = new RadioButton((Context)this);
         RadioGroup var16 = var36;
         int $i$a$_apply_LocaleConditionEditActivity$onCreate$2$1_5_54_4 = 0;
         var14.setId(var9);
         var14.setText(L10n.INSTANCE.str((Context)this, labelRes_4));
         var14.setPadding(0, pad / 3, 0, pad / 3);
         var16.addView((View)var14);
      }

      RadioGroup var37 = this.radioGroup;
      if (this.radioGroup == null) {
         Intrinsics.throwUninitializedPropertyAccessException("radioGroup");
         var37 = null;
      }

var37.setOnCheckedChangeListener((p0, p1) -> LocaleConditionEditActivity.onCreate$lambda$3(this, p0, p1));
      RadioGroup var10001 = this.radioGroup;
      if (this.radioGroup == null) {
         Intrinsics.throwUninitializedPropertyAccessException("radioGroup");
         var10001 = null;
      }

      save.addView((View)var10001);
      TextView var23 = new TextView((Context)this);
      $i$a$_apply_LocaleConditionEditActivity$onCreate$content$1_1_41_0 = 0;
      var23.setText(L10n.INSTANCE.str((Context)this, string.automation_value_plain));
      var23.setPadding(0, pad, 0, 0);
      var23.setVisibility(8);
      this.valueLabel = var23;
      TextView var39 = this.valueLabel;
      if (this.valueLabel == null) {
         Intrinsics.throwUninitializedPropertyAccessException("valueLabel");
         var39 = null;
      }

      save.addView((View)var39);
      EditText var24 = new EditText((Context)this);
      $i$a$_apply_LocaleConditionEditActivity$onCreate$content$1_1_41_0 = 0;
      var24.setInputType(1);
      var24.setVisibility(8);
      this.valueInput = var24;
      EditText var40 = this.valueInput;
      if (this.valueInput == null) {
         Intrinsics.throwUninitializedPropertyAccessException("valueInput");
         var40 = null;
      }

      save.addView((View)var40);
      Button var25 = new Button((Context)this);
      int $i$a$_apply_LocaleConditionEditActivity$onCreate$save$1_8_81_0 = 0;
      var25.setText(L10n.INSTANCE.str((Context)this, string.automation_save));
      var25.setGravity(17);
      var25.setOnClickListener((p0) -> LocaleConditionEditActivity.onCreate$lambda$6$0(this, p0));
      View var41 = (View)var25;
      LayoutParams var26 = new LayoutParams(-1, -2);
      View var19 = var41;
      $i$a$_apply_LocaleConditionEditActivity$onCreate$save$1_8_81_0 = 0;
      var26.topMargin = pad;
      Unit var20 = Unit.INSTANCE;
      save.addView(var19, (android.view.ViewGroup.LayoutParams)var26);
      if (!this.prefill()) {
         var37 = this.radioGroup;
         if (this.radioGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioGroup");
            var37 = null;
         }

         var37.check(0);
      }

      ScrollView var27 = new ScrollView((Context)this);
      $i$a$_apply_LocaleConditionEditActivity$onCreate$save$1_8_81_0 = 0;
      var27.addView((View)save);
      this.setContentView((View)var27);
   }

   private final boolean prefill() {
      Object var12 = null;
      Pair var10000 = LocaleApi.INSTANCE.parseCondition(this.getIntent().getBundleExtra("com.twofortyfouram.locale.intent.extra.BUNDLE"));
      if (var10000 == null) {
         return false;
      } else {
         Pair parsed = var10000;
         String check = (String)parsed.component1();
         String equals = (String)parsed.component2();
         List $this$indexOfFirst_1 = this.checks;
         int $i$f$indexOfFirst_1_101 = 0;
         int index_1 = 0;
         Iterator var8 = $this$indexOfFirst_1.iterator();

         while (true) {
            if (!var8.hasNext()) {
               var12 = -1;
               break;
            }

            Object item_1 = var8.next();
            Triple it_2 = (Triple)item_1;
            int $i$a$_indexOfFirst_LocaleConditionEditActivity$prefill$idx$1_2_135_0 = 0;
            if (Intrinsics.areEqual(it_2.getFirst(), check)) {
               var12 = index_1;
               break;
            }

            index_1++;
         }

         int idx = (Integer)var12;
         if (idx < 0) {
            return false;
         } else {
            RadioGroup var13 = this.radioGroup;
            if (this.radioGroup == null) {
               Intrinsics.throwUninitializedPropertyAccessException("radioGroup");
               var13 = null;
            }

            var13.check(idx);
            if ((Boolean)this.checks.get(idx).getThird()) {
               EditText var14 = this.valueInput;
               if (this.valueInput == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("valueInput");
                  var14 = null;
               }

               String var10001 = equals;
               if (equals == null) {
                  var10001 = "";
               }

               var14.setText(var10001);
            }

            return true;
         }
      }
   }

   private final void onSave() {
      Object var16 = null;
      RadioGroup var10000 = this.radioGroup;
      if (this.radioGroup == null) {
         Intrinsics.throwUninitializedPropertyAccessException("radioGroup");
         var10000 = null;
      }

      int checkedId = var10000.getCheckedRadioButtonId();
      int idx = (0 <= checkedId ? checkedId < this.checks.size() : false) ? checkedId : 0;
      Triple var3 = this.checks.get(idx);
      String check = (String)var3.component1();
      int labelRes = ((Number)var3.component2()).intValue();
      boolean needsValue = (Boolean)var3.component3();
      String var15;
      if (needsValue) {
         EditText var14 = this.valueInput;
         if (this.valueInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("valueInput");
            var14 = null;
         }

         var15 = StringsKt.trim(var14.getText().toString()).toString();
      } else {
         var15 = null;
      }

      String value;
      label44: {
         value = var15;
         String blurbLabel = L10n.INSTANCE.str((Context)this, labelRes);
         if (needsValue) {
            CharSequence data = value;
            if (data != null && data.length() != 0) {
               var16 = blurbLabel + " " + value;
               break label44;
            }
         }

         var16 = blurbLabel;
      }

      String blurb = (String)var16;
      Intent var11 = new Intent();
      int $i$a$_apply_LocaleConditionEditActivity$onSave$data$1_1_120_0 = 0;
      var11.putExtra("com.twofortyfouram.locale.intent.extra.BUNDLE", LocaleApi.INSTANCE.buildConditionBundle(check, value));
      var11.putExtra("com.twofortyfouram.locale.intent.extra.BLURB", blurb);
      this.setResult(-1, var11);
      this.finish();
   }

   private static final void onCreate$lambda$6$0(LocaleConditionEditActivity this$0, View it) {
      this$0.onSave();
   }

   private static final void onCreate$lambda$3(LocaleConditionEditActivity this$0, RadioGroup var1, int checkedId) {
      Intrinsics.checkNotNullParameter(var1, "<unused var>");
      Triple var10000 = (Triple)CollectionsKt.getOrNull(this$0.checks, checkedId);
      boolean needsValue = var10000 != null ? (Boolean)var10000.getThird() : false;
      int vis = needsValue ? 0 : 8;
      TextView var5 = this$0.valueLabel;
      if (this$0.valueLabel == null) {
         Intrinsics.throwUninitializedPropertyAccessException("valueLabel");
         var5 = null;
      }

      var5.setVisibility(vis);
      EditText var6 = this$0.valueInput;
      if (this$0.valueInput == null) {
         Intrinsics.throwUninitializedPropertyAccessException("valueInput");
         var6 = null;
      }

      var6.setVisibility(vis);
   }
}
