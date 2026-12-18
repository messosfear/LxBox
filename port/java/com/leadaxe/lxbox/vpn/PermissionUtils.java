package com.leadaxe.lxbox.vpn;

import android.content.Context;
import android.os.Build.VERSION;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class PermissionUtils {
   @NotNull
   public static final PermissionUtils INSTANCE = new PermissionUtils();

   private PermissionUtils() {
   }

   public final boolean has(@NotNull Context ctx, @NotNull String name, int minSdk) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(name, "name");
      return VERSION.SDK_INT < minSdk ? true : ctx.checkSelfPermission(name) == 0;
   }

   // $VF: synthetic method
   public static boolean has$default(PermissionUtils var0, Context var1, String var2, int var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      return var0.has(var1, var2, var3);
   }
}
