package com.leadaxe.lxbox.vpn;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class TaildropCancelReceiver extends BroadcastReceiver {
   public void onReceive(@NotNull Context context, @NotNull Intent intent) {
      Intrinsics.checkNotNullParameter(context, "context");
      Intrinsics.checkNotNullParameter(intent, "intent");
      if (Intrinsics.areEqual(intent.getAction(), "com.leadaxe.lxbox.taildrop.CANCEL_SEND")) {
         int id = intent.getIntExtra("send_id", -1);
         if (id >= 0) {
            Taildrop.INSTANCE.cancelSend(context, id);
         }
      }
   }
}
