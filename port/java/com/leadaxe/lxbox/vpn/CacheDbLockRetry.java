package com.leadaxe.lxbox.vpn;

import android.util.Log;
import kotlin.PublishedApi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

public final class CacheDbLockRetry {
   @NotNull
   public static final CacheDbLockRetry INSTANCE = new CacheDbLockRetry();
   @NotNull
   private static final String TAG = "LxBox/CacheDb";

   private CacheDbLockRetry() {
   }

   public final boolean isLockTimeout(@NotNull Throwable t) {
      Intrinsics.checkNotNullParameter(t, "t");
      String var10000 = t.getMessage();
      if (var10000 == null) {
         return false;
      } else {
         String m = var10000;
         return StringsKt.contains(m, "initialize cache-file", false) && StringsKt.contains(m, "timeout", false);
      }
   }

   public final <T> T startOrRetry(@NotNull String where, @NotNull Function0<? extends T> start) {
      Intrinsics.checkNotNullParameter(where, "where");
      Intrinsics.checkNotNullParameter(start, "start");
      int $i$f$startOrRetry = 0;

      Object var4;
      try {
         var4 = start.invoke();
      } catch (Throwable var6) {
         if (!this.isLockTimeout(var6)) {
            throw var6;
         }

         this.onLockTimeout(where, var6);
         var4 = start.invoke();
      }

      return (T)var4;
   }

   @PublishedApi
   public final void onLockTimeout(@NotNull String where, @NotNull Throwable t) {
      Intrinsics.checkNotNullParameter(where, "where");
      Intrinsics.checkNotNullParameter(t, "t");
      Log.w("LxBox/CacheDb", "[" + where + "] start failed on cache.db lock (" + t.getMessage() + ") → delete cache.db, retry once");
      BoxVpnService.Companion.deleteCacheDbFile$app_debug();
   }
}
