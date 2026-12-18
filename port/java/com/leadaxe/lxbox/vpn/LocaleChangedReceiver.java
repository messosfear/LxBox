package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nLocaleChangedReceiver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocaleChangedReceiver.kt\ncom/leadaxe/lxbox/vpn/LocaleChangedReceiver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,31:1\n1#2:32\n*E\n"})
public final class LocaleChangedReceiver extends BroadcastReceiver {
   @NotNull
   public static final LocaleChangedReceiver.Companion Companion = new LocaleChangedReceiver.Companion(null);
   @NotNull
   private static final String TAG = "LocaleChangedReceiver";

   public void onReceive(@NotNull Context context, @NotNull Intent intent) {
      Intrinsics.checkNotNullParameter(context, "context");
      Intrinsics.checkNotNullParameter(intent, "intent");
      if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.LOCALE_CHANGED")) {
         if (Intrinsics.areEqual(L10n.INSTANCE.setting(context), "system")) {
            Log.d("LocaleChangedReceiver", "system locale changed → refresh native surfaces");
            LocaleChangedReceiver var3 = this;

            Object $this$onReceive_u24lambda_u240_1;
            try {
               $this$onReceive_u24lambda_u240_1 = var3;
               int $i$a$_runCatching_LocaleChangedReceiver$onReceive$1_1_27_0 = 0;
               L10n var10000 = L10n.INSTANCE;
               Context var10001 = context.getApplicationContext();
               Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
               var10000.refreshSurfaces(var10001);
               $this$onReceive_u24lambda_u240_1 = (LocaleChangedReceiver)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var7) {
               $this$onReceive_u24lambda_u240_1 = (LocaleChangedReceiver)KotlinResult.ok(ResultKt.createFailure(var7));
            }

            Throwable var10 = KotlinResult.exceptionOrNull($this$onReceive_u24lambda_u240_1);
            if (var10 != null) {
               $this$onReceive_u24lambda_u240_1 = var10;
               int $i$a$_onFailure_LocaleChangedReceiver$onReceive$2_3_28_0 = 0;
               Log.w("LocaleChangedReceiver", "refreshSurfaces failed: " + ((Throwable)$this$onReceive_u24lambda_u240_1).getMessage());
            }
         }
      }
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
