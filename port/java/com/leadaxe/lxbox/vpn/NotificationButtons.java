package com.leadaxe.lxbox.vpn;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class NotificationButtons {
   @NotNull
   public static final NotificationButtons INSTANCE = new NotificationButtons();
   @NotNull
   public static final String STOP = "stop";
   @NotNull
   public static final String RESTART = "restart";
   @NotNull
   public static final String SEND = "send";

   private NotificationButtons() {
   }

   public final boolean enabled(@NotNull Context ctx, @NotNull String button) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(button, "button");
      switch (button.hashCode()) {
         case 3526536:
            if (button.equals("send")) {
               return BootReceiver.Companion.isNotificationSend(ctx);
            }
            break;
         case 3540994:
            if (button.equals("stop")) {
               return BootReceiver.Companion.isNotificationStop(ctx);
            }
            break;
         case 1097506319:
            if (button.equals("restart")) {
               return BootReceiver.Companion.isNotificationRestart(ctx);
            }
      }

      return true;
   }
}
