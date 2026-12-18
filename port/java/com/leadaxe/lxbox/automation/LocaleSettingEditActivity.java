package com.leadaxe.lxbox.automation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.LinearLayout.LayoutParams;
import com.leadaxe.lxbox.R.string;
import com.leadaxe.lxbox.vpn.L10n;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nLocaleSettingEditActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocaleSettingEditActivity.kt\ncom/leadaxe/lxbox/automation/LocaleSettingEditActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1924#2,3:199\n363#2,7:203\n1#3:202\n*S KotlinDebug\n*F\n+ 1 LocaleSettingEditActivity.kt\ncom/leadaxe/lxbox/automation/LocaleSettingEditActivity\n*L\n78#1:199,3\n169#1:203,7\n*E\n"})
public final class LocaleSettingEditActivity extends Activity {
   @NotNull
   private final List<LocaleSettingEditActivity.Cmd> commands;
   private RadioGroup radioGroup;
   private TextView extraLabel;
   private Spinner extraSpinner;
   private EditText extraInput;
   @NotNull
   private List<String> nodes;
   @NotNull
   private List<String> groups;

   public LocaleSettingEditActivity() {
      LocaleSettingEditActivity.Cmd[] var1 = new LocaleSettingEditActivity.Cmd[]{
         new LocaleSettingEditActivity.Cmd("switch-node", string.automation_cmd_switch_node, "tag", LocaleSettingEditActivity.Source.NODES),
         new LocaleSettingEditActivity.Cmd("set-group", string.automation_cmd_set_group, "group", LocaleSettingEditActivity.Source.GROUPS),
         new LocaleSettingEditActivity.Cmd("urltest-group", string.automation_cmd_urltest_group, "group", LocaleSettingEditActivity.Source.GROUPS),
         new LocaleSettingEditActivity.Cmd("urltest-all", string.automation_cmd_urltest_all, null, LocaleSettingEditActivity.Source.NONE),
         new LocaleSettingEditActivity.Cmd("refresh-subs", string.automation_cmd_refresh_subs, null, LocaleSettingEditActivity.Source.NONE),
         new LocaleSettingEditActivity.Cmd("rebuild-config", string.automation_cmd_rebuild_config, null, LocaleSettingEditActivity.Source.NONE),
         new LocaleSettingEditActivity.Cmd("reset-network", string.automation_cmd_reset_network, null, LocaleSettingEditActivity.Source.NONE)
      };
      this.commands = CollectionsKt.listOf(var1);
      this.nodes = CollectionsKt.emptyList();
      this.groups = CollectionsKt.emptyList();
   }

   protected void onCreate(@Nullable Bundle savedInstanceState) {
      super.onCreate(savedInstanceState);
      this.setTitle(L10n.INSTANCE.str((Context)this, string.app_name));
      this.nodes = LocaleApi.INSTANCE.cachedNodes((Context)this);
      this.groups = LocaleApi.INSTANCE.cachedGroups((Context)this);
      int pad = (int)(16 * this.getResources().getDisplayMetrics().density);
      LinearLayout save = new LinearLayout((Context)this);
      int $i$a$_apply_LocaleSettingEditActivity$onCreate$content$1_1_66_0 = 0;
      save.setOrientation(1);
      save.setPadding(pad, pad, pad, pad);
      TextView var20 = new TextView((Context)this);
      $i$a$_apply_LocaleSettingEditActivity$onCreate$content$1_1_66_0 = 0;
      var20.setText(L10n.INSTANCE.str((Context)this, string.automation_command_prompt));
      var20.setPadding(0, 0, 0, pad / 2);
      save.addView((View)var20);
      this.radioGroup = new RadioGroup((Context)this);
      Iterable $this$forEachIndexed_3 = this.commands;
      int $i$f$forEachIndexed_3_78 = 0;
      $i$a$_apply_LocaleSettingEditActivity$onCreate$content$1_1_66_0 = 0;

      for (Object item_3 : $this$forEachIndexed_3) {
         int var9 = $i$a$_apply_LocaleSettingEditActivity$onCreate$content$1_1_66_0++;
         if (var9 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         LocaleSettingEditActivity.Cmd var10 = (LocaleSettingEditActivity.Cmd)item_3;
         int $i$a$_forEachIndexed_LocaleSettingEditActivity$onCreate$2_4_200_0 = 0;
         RadioGroup var37 = this.radioGroup;
         if (this.radioGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioGroup");
            var37 = null;
         }

         RadioButton var13 = new RadioButton((Context)this);
         RadioGroup var15 = var37;
         int $i$a$_apply_LocaleSettingEditActivity$onCreate$2$1_5_79_4 = 0;
         var13.setId(var9);
         var13.setText(L10n.INSTANCE.str((Context)this, var10.getLabelRes()));
         var13.setPadding(0, pad / 3, 0, pad / 3);
         var15.addView((View)var13);
      }

      RadioGroup var38 = this.radioGroup;
      if (this.radioGroup == null) {
         Intrinsics.throwUninitializedPropertyAccessException("radioGroup");
         var38 = null;
      }

var38.setOnCheckedChangeListener((p0, p1) -> LocaleSettingEditActivity.onCreate$lambda$3(this, p0, p1));
      RadioGroup var10001 = this.radioGroup;
      if (this.radioGroup == null) {
         Intrinsics.throwUninitializedPropertyAccessException("radioGroup");
         var10001 = null;
      }

      save.addView((View)var10001);
      TextView var22 = new TextView((Context)this);
      $i$a$_apply_LocaleSettingEditActivity$onCreate$content$1_1_66_0 = 0;
      var22.setPadding(0, pad, 0, 0);
      var22.setVisibility(8);
      this.extraLabel = var22;
      TextView var40 = this.extraLabel;
      if (this.extraLabel == null) {
         Intrinsics.throwUninitializedPropertyAccessException("extraLabel");
         var40 = null;
      }

      save.addView((View)var40);
      Spinner var23 = new Spinner((Context)this);
      $i$a$_apply_LocaleSettingEditActivity$onCreate$content$1_1_66_0 = 0;
      var23.setVisibility(8);
      this.extraSpinner = var23;
      Spinner var41 = this.extraSpinner;
      if (this.extraSpinner == null) {
         Intrinsics.throwUninitializedPropertyAccessException("extraSpinner");
         var41 = null;
      }

      save.addView((View)var41);
      EditText var24 = new EditText((Context)this);
      $i$a$_apply_LocaleSettingEditActivity$onCreate$content$1_1_66_0 = 0;
      var24.setInputType(1);
      var24.setVisibility(8);
      this.extraInput = var24;
      EditText var42 = this.extraInput;
      if (this.extraInput == null) {
         Intrinsics.throwUninitializedPropertyAccessException("extraInput");
         var42 = null;
      }

      save.addView((View)var42);
      Button var25 = new Button((Context)this);
      int $i$a$_apply_LocaleSettingEditActivity$onCreate$save$1_9_103_0 = 0;
      var25.setText(L10n.INSTANCE.str((Context)this, string.automation_save));
      var25.setGravity(17);
      var25.setOnClickListener((p0) -> LocaleSettingEditActivity.onCreate$lambda$7$0(this, p0));
      View var43 = (View)var25;
      LayoutParams var26 = new LayoutParams(-1, -2);
      View var18 = var43;
      $i$a$_apply_LocaleSettingEditActivity$onCreate$save$1_9_103_0 = 0;
      var26.topMargin = pad;
      Unit var19 = Unit.INSTANCE;
      save.addView(var18, (android.view.ViewGroup.LayoutParams)var26);
      if (!this.prefill()) {
         var38 = this.radioGroup;
         if (this.radioGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("radioGroup");
            var38 = null;
         }

         var38.check(0);
      }

      ScrollView var27 = new ScrollView((Context)this);
      $i$a$_apply_LocaleSettingEditActivity$onCreate$save$1_9_103_0 = 0;
      var27.addView((View)save);
      this.setContentView((View)var27);
   }

   private final void updateExtra(int checkedId, String preset) {
      LocaleSettingEditActivity.Cmd c = (LocaleSettingEditActivity.Cmd)CollectionsKt.getOrNull(this.commands, checkedId);
      String extra = c != null ? c.getExtra() : null;
      if (c != null && extra != null) {
         List options = switch (c.getSource()) {
            case NODES -> this.nodes;
            case GROUPS -> this.groups;
            case NONE -> CollectionsKt.emptyList();
            default -> throw new NoWhenBranchMatchedException();
         };
         TextView var13 = this.extraLabel;
         if (this.extraLabel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extraLabel");
            var13 = null;
         }

         L10n var10001 = L10n.INSTANCE;
         Context var10002 = (Context)this;
         int var10003 = string.automation_value_label;
         Object[] var6 = new Object[]{extra};
         var13.setText(var10001.str(var10002, var10003, var6));
         var13 = this.extraLabel;
         if (this.extraLabel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extraLabel");
            var13 = null;
         }

         var13.setVisibility(0);
         if (!options.isEmpty()) {
            Spinner var15 = this.extraSpinner;
            if (this.extraSpinner == null) {
               Intrinsics.throwUninitializedPropertyAccessException("extraSpinner");
               var15 = null;
            }

            var15.setAdapter((SpinnerAdapter)(new ArrayAdapter((Context)this, 17367049, options)));
            if (preset != null) {
               int $i$a$_let_LocaleSettingEditActivity$updateExtra$1_1_142_0 = 0;
               int i_1 = options.indexOf(preset);
               if (i_1 >= 0) {
                  Spinner var16 = this.extraSpinner;
                  if (this.extraSpinner == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("extraSpinner");
                     var16 = null;
                  }

                  var16.setSelection(i_1);
               }
            }

            Spinner var17 = this.extraSpinner;
            if (this.extraSpinner == null) {
               Intrinsics.throwUninitializedPropertyAccessException("extraSpinner");
               var17 = null;
            }

            var17.setVisibility(0);
            EditText var18 = this.extraInput;
            if (this.extraInput == null) {
               Intrinsics.throwUninitializedPropertyAccessException("extraInput");
               var18 = null;
            }

            var18.setVisibility(8);
         } else {
            EditText var19 = this.extraInput;
            if (this.extraInput == null) {
               Intrinsics.throwUninitializedPropertyAccessException("extraInput");
               var19 = null;
            }

            String var22 = preset;
            if (preset == null) {
               var22 = "";
            }

            var19.setText(var22);
            EditText var20 = this.extraInput;
            if (this.extraInput == null) {
               Intrinsics.throwUninitializedPropertyAccessException("extraInput");
               var20 = null;
            }

            var20.setVisibility(0);
            Spinner var21 = this.extraSpinner;
            if (this.extraSpinner == null) {
               Intrinsics.throwUninitializedPropertyAccessException("extraSpinner");
               var21 = null;
            }

            var21.setVisibility(8);
         }
      } else {
         TextView var10000 = this.extraLabel;
         if (this.extraLabel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extraLabel");
            var10000 = null;
         }

         var10000.setVisibility(8);
         Spinner var10 = this.extraSpinner;
         if (this.extraSpinner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extraSpinner");
            var10 = null;
         }

         var10.setVisibility(8);
         EditText var11 = this.extraInput;
         if (this.extraInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extraInput");
            var11 = null;
         }

         var11.setVisibility(8);
      }
   }

   private final String currentExtraValue() {
      Spinner var10000 = this.extraSpinner;
      if (this.extraSpinner == null) {
         Intrinsics.throwUninitializedPropertyAccessException("extraSpinner");
         var10000 = null;
      }

      String var5;
      if (var10000.getVisibility() == 0) {
         var10000 = this.extraSpinner;
         if (this.extraSpinner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extraSpinner");
            var10000 = null;
         }

         var10000 = (Spinner)var10000.getSelectedItem();
         if (var10000 != null) {
            String var3 = var10000.toString();
            if (var3 != null) {
               return var3;
            }
         }

         var5 = "";
      } else {
         EditText var4 = this.extraInput;
         if (this.extraInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extraInput");
            var4 = null;
         }

         var5 = StringsKt.trim(var4.getText().toString()).toString();
      }

      return var5;
   }

   private final boolean prefill() {
      Object var13 = null;
      Pair var10000 = LocaleApi.INSTANCE.parseSetting(this.getIntent().getBundleExtra("com.twofortyfouram.locale.intent.extra.BUNDLE"));
      if (var10000 == null) {
         return false;
      } else {
         Pair parsed = var10000;
         String cmd = (String)parsed.component1();
         Map args = (Map)parsed.component2();
         List $this$indexOfFirst_1 = this.commands;
         int $i$f$indexOfFirst_1_169 = 0;
         int index_1 = 0;
         Iterator var8 = $this$indexOfFirst_1.iterator();

         while (true) {
            if (!var8.hasNext()) {
               var13 = -1;
               break;
            }

            Object item_1 = var8.next();
            LocaleSettingEditActivity.Cmd it_2 = (LocaleSettingEditActivity.Cmd)item_1;
            int $i$a$_indexOfFirst_LocaleSettingEditActivity$prefill$idx$1_2_205_0 = 0;
            if (Intrinsics.areEqual(it_2.getCmd(), cmd)) {
               var13 = index_1;
               break;
            }

            index_1++;
         }

         int idx = (Integer)var13;
         if (idx < 0) {
            return false;
         } else {
            RadioGroup var14 = this.radioGroup;
            if (this.radioGroup == null) {
               Intrinsics.throwUninitializedPropertyAccessException("radioGroup");
               var14 = null;
            }

            var14.check(idx);
            String extraName = this.commands.get(idx).getExtra();
            String var15;
            if (extraName != null) {
               var15 = (String)args.get(extraName);
               var15 = var15 != null ? var15.toString() : null;
            } else {
               var15 = null;
            }

            this.updateExtra(idx, var15);
            return true;
         }
      }
   }

   private final void onSave() {
      RadioGroup var10000 = this.radioGroup;
      if (this.radioGroup == null) {
         Intrinsics.throwUninitializedPropertyAccessException("radioGroup");
         var10000 = null;
      }

      int checkedId = var10000.getCheckedRadioButtonId();
      int idx = (0 <= checkedId ? checkedId < this.commands.size() : false) ? checkedId : 0;
      LocaleSettingEditActivity.Cmd c = this.commands.get(idx);
      Map args = new LinkedHashMap();
      String label = L10n.INSTANCE.str((Context)this, c.getLabelRes());
      Object blurb = null;
      blurb = label;
      if (c.getExtra() != null) {
         String value = this.currentExtraValue();
         args.put(c.getExtra(), value);
         if (value.length() > 0) {
            blurb = label + " → " + value;
         }
      }

      Intent var8 = new Intent();
      int $i$a$_apply_LocaleSettingEditActivity$onSave$data$1_1_190_0 = 0;
      var8.putExtra("com.twofortyfouram.locale.intent.extra.BUNDLE", LocaleApi.INSTANCE.buildSettingBundle(c.getCmd(), args));
      var8.putExtra("com.twofortyfouram.locale.intent.extra.BLURB", (String)blurb);
      this.setResult(-1, var8);
      this.finish();
   }

   private static final void onCreate$lambda$7$0(LocaleSettingEditActivity this$0, View it) {
      this$0.onSave();
   }

   private static final void onCreate$lambda$3(LocaleSettingEditActivity this$0, RadioGroup var1, int checkedId) {
      Intrinsics.checkNotNullParameter(var1, "<unused var>");
      this$0.updateExtra(checkedId, null);
   }

      private static final class Cmd {
      @NotNull
      private final String cmd;
      private final int labelRes;
      @Nullable
      private final String extra;
      @NotNull
      private final LocaleSettingEditActivity.Source source;

      public Cmd(@NotNull String cmd, int labelRes, @Nullable String extra, @NotNull LocaleSettingEditActivity.Source source) {

super();
         Intrinsics.checkNotNullParameter(cmd, "cmd");
         Intrinsics.checkNotNullParameter(source, "source");

         this.cmd = cmd;
         this.labelRes = labelRes;
         this.extra = extra;
         this.source = source;
      }

      @NotNull
      public final String getCmd() {
         return this.cmd;
      }

      public final int getLabelRes() {
         return this.labelRes;
      }

      @Nullable
      public final String getExtra() {
         return this.extra;
      }

      @NotNull
      public final LocaleSettingEditActivity.Source getSource() {
         return this.source;
      }

      @NotNull
      public final String component1() {
         return this.cmd;
      }

      public final int component2() {
         return this.labelRes;
      }

      @Nullable
      public final String component3() {
         return this.extra;
      }

      @NotNull
      public final LocaleSettingEditActivity.Source component4() {
         return this.source;
      }

      @NotNull
      public final LocaleSettingEditActivity.Cmd copy(
         @NotNull String cmd, int labelRes, @Nullable String extra, @NotNull LocaleSettingEditActivity.Source source
      ) {
         Intrinsics.checkNotNullParameter(cmd, "cmd");
         Intrinsics.checkNotNullParameter(source, "source");
         return new LocaleSettingEditActivity.Cmd(cmd, labelRes, extra, source);
      }

      // $VF: synthetic method
      public static LocaleSettingEditActivity.Cmd copy$default(
         LocaleSettingEditActivity.Cmd var0, String var1, int var2, String var3, LocaleSettingEditActivity.Source var4, int var5, Object var6
      ) {
         if ((var5 & 1) != 0) {
            var1 = var0.cmd;
         }

         if ((var5 & 2) != 0) {
            var2 = var0.labelRes;
         }

         if ((var5 & 4) != 0) {
            var3 = var0.extra;
         }

         if ((var5 & 8) != 0) {
            var4 = var0.source;
         }

         return var0.copy(var1, var2, var3, var4);
      }

      @NotNull
      @Override
      public String toString() {
         return "Cmd(cmd=" + this.cmd + ", labelRes=" + this.labelRes + ", extra=" + this.extra + ", source=" + this.source + ")";
      }

      @Override
      public int hashCode() {
         int result = this.cmd.hashCode();
         result = result * 31 + Integer.hashCode(this.labelRes);
         result = result * 31 + (this.extra == null ? 0 : this.extra.hashCode());
         return result * 31 + this.source.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         Object $VALUES = null;
         if (this == other) {
            return true;
         } else if (!(other instanceof LocaleSettingEditActivity.Cmd var2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.cmd, var2.cmd)) {
            return false;
         } else if (this.labelRes != var2.labelRes) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.extra, var2.extra) ? false : this.source == var2.source;
         }
      }
   }

      private static enum Source {
      NONE,
      NODES,
      GROUPS;

      // $VF: synthetic field
      private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($values());

      @NotNull
      public static EnumEntries<LocaleSettingEditActivity.Source> getEntries() {
         return $ENTRIES;
      }

      // $VF: synthetic method
      private static final LocaleSettingEditActivity.Source[] $values() {
         return new LocaleSettingEditActivity.Source[]{NONE, NODES, GROUPS};
      }
   }

   // $VF: synthetic class
      public static final class WhenMappings {
      // $VF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[LocaleSettingEditActivity.Source.values().length];

         try {
            var0[LocaleSettingEditActivity.Source.NODES.ordinal()] = 1;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[LocaleSettingEditActivity.Source.GROUPS.ordinal()] = 2;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[LocaleSettingEditActivity.Source.NONE.ordinal()] = 3;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
