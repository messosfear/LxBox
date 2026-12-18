package com.leadaxe.lxbox.automation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.leadaxe.lxbox.R.string;
import com.leadaxe.lxbox.vpn.L10n;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LocaleQuickActionActivity extends Activity {
   @NotNull
   public static final LocaleQuickActionActivity.Companion Companion = new LocaleQuickActionActivity.Companion(null);
   @NotNull
   private static final Map<String, Pair<String, Integer>> ALIAS_CMD;

   protected void onCreate(@Nullable Bundle savedInstanceState) {
      super.onCreate(savedInstanceState);
      ComponentName var10000 = this.getIntent().getComponent();
      String alias = var10000 != null ? var10000.getClassName() : null;
      Pair var11 = ALIAS_CMD.get(alias);
      if (var11 == null) {
         var11 = TuplesKt.to("toggle-vpn", string.automation_blurb_toggle);
      }

      Pair entry = var11;
      String cmd = (String)entry.component1();
      int blurbRes = ((Number)entry.component2()).intValue();
      String blurb = L10n.INSTANCE.str((Context)this, blurbRes);
      Intent var8 = new Intent();
      int $i$a$_apply_LocaleQuickActionActivity$onCreate$data$1_1_42_0 = 0;
      var8.putExtra("com.twofortyfouram.locale.intent.extra.BUNDLE", LocaleApi.INSTANCE.buildSettingBundle(cmd, MapsKt.emptyMap()));
      var8.putExtra("com.twofortyfouram.locale.intent.extra.BLURB", blurb);
      this.setResult(-1, var8);
      this.finish();
   }

   static {
      Pair[] var0 = new Pair[]{
         TuplesKt.to("com.leadaxe.lxbox.automation.LocaleStartAlias", TuplesKt.to("start-vpn", string.automation_blurb_start)),
         TuplesKt.to("com.leadaxe.lxbox.automation.LocaleStopAlias", TuplesKt.to("stop-vpn", string.automation_blurb_stop)),
         TuplesKt.to("com.leadaxe.lxbox.automation.LocaleToggleAlias", TuplesKt.to("toggle-vpn", string.automation_blurb_toggle))
      };
      ALIAS_CMD = MapsKt.mapOf(var0);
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
