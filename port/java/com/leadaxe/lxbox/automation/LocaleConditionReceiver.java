package com.leadaxe.lxbox.automation;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import com.leadaxe.lxbox.vpn.AutomationCache;
import com.leadaxe.lxbox.vpn.TunnelState;
import com.leadaxe.lxbox.vpn.VpnStatus;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nLocaleConditionReceiver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocaleConditionReceiver.kt\ncom/leadaxe/lxbox/automation/LocaleConditionReceiver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
public final class LocaleConditionReceiver extends BroadcastReceiver {
   @NotNull
   public static final LocaleConditionReceiver.Companion Companion = new LocaleConditionReceiver.Companion(null);
   @NotNull
   private static final String TAG = "LocaleCondition";

   public void onReceive(@NotNull Context context, @NotNull Intent intent) {
      Intrinsics.checkNotNullParameter(context, "context");
      Intrinsics.checkNotNullParameter(intent, "intent");

      try {
         if (!Intrinsics.areEqual(intent.getAction(), "com.twofortyfouram.locale.intent.action.QUERY_CONDITION")) {
            this.setResultCode(18);
            return;
         }

         Pair parsed = LocaleApi.INSTANCE.parseCondition(intent.getBundleExtra("com.twofortyfouram.locale.intent.extra.BUNDLE"));
         if (parsed == null) {
            Log.w("LocaleCondition", "QUERY — invalid/missing bundle → UNKNOWN");
            this.setResultCode(18);
            return;
         }

         String check = (String)parsed.component1();
         String equals = (String)parsed.component2();
         int result = this.evaluate(context, check, equals);
         Log.d("LocaleCondition", "query check=" + check + " equals=" + equals + " → " + result);
         this.setResultCode(result);
      } catch (Throwable var9) {
         Log.e("LocaleCondition", "onReceive failed → UNKNOWN", var9);
         LocaleConditionReceiver check = this;

         try {
            int $i$a$_runCatching_LocaleConditionReceiver$onReceive$1_1_47_0 = 0;
            check.setResultCode(18);
            Object var11 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var8) {
            Object var6 = KotlinResult.ok(ResultKt.createFailure(var8));
         }
      }
   }

   private final int evaluate(Context context, String check, String equals) {
      SharedPreferences prefs = AutomationCache.INSTANCE.prefs(context);
      switch (check.hashCode()) {
         case -1097677719:
            if (check.equals("active-node")) {
               return this.matchCached(prefs.getString("active_node", null), equals);
            }
            break;
         case -809969132:
            if (check.equals("vpn-up")) {
               return this.satisfied(TunnelState.INSTANCE.getStatus() == VpnStatus.Started);
            }
            break;
         case 325364984:
            if (check.equals("active-group")) {
               return this.matchCached(prefs.getString("active_group", null), equals);
            }
      }

      return 18;
   }

   private final int matchCached(String cached, String equals) {
      CharSequence var3 = equals;
      return var3 != null && var3.length() != 0 && cached != null ? this.satisfied(Intrinsics.areEqual(cached, equals)) : 18;
   }

   private final int satisfied(boolean value) {
      return value ? 16 : 17;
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
