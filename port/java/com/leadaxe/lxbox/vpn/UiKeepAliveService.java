package com.leadaxe.lxbox.vpn;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.leadaxe.lxbox.MainActivity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class UiKeepAliveService extends Service {
   @NotNull
   private final Binder binder = new Binder();

   @NotNull
   public IBinder onBind(@Nullable Intent intent) {
      return (IBinder)this.binder;
   }

   public void onDestroy() {
      super.onDestroy();
      MainActivity.Companion.exitIfWindowless();
   }
}
