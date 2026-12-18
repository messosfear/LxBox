package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.net.IpPrefix;
import androidx.annotation.RequiresApi;
import io.nekohasekai.libbox.RoutePrefix;
import io.nekohasekai.libbox.StringIterator;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Result.Companion;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class ExtensionsKt {
   @NotNull
   public static final List<String> toList(@NotNull StringIterator $this$toList) {
      Intrinsics.checkNotNullParameter($this$toList, "<this>");
      List var1 = new ArrayList();
      ExtensionsKt $this$toList_u24lambda_u240_1 = (ExtensionsKt)var1;
      int $i$a$_apply_ExtensionsKt$toList$1_1_12_0 = 0;

      while ($this$toList.hasNext()) {
         String var10001 = $this$toList.next();
         Intrinsics.checkNotNullExpressionValue(var10001, "next(...)");
         $this$toList_u24lambda_u240_1.add(var10001);
      }

      return var1;
   }

   @RequiresApi(33)
   @NotNull
   public static final IpPrefix toIpPrefix(@NotNull RoutePrefix $this$toIpPrefix) {
      Intrinsics.checkNotNullParameter($this$toIpPrefix, "<this>");
      return new IpPrefix(InetAddress.getByName($this$toIpPrefix.address()), $this$toIpPrefix.prefix());
   }

   public static final <T> void tryResumeWithException(@NotNull Continuation<? super T> $this$tryResumeWithException, @NotNull Throwable exception) {
      Intrinsics.checkNotNullParameter($this$tryResumeWithException, "<this>");
      Intrinsics.checkNotNullParameter(exception, "exception");

      try {
         Companion var2 = Result.Companion;
         $this$tryResumeWithException.resumeWith(KotlinResult.ok(ResultKt.createFailure(exception)));
      } catch (IllegalStateException var3) {
      }
   }
}
