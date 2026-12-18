package com.leadaxe.lxbox.vpn;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nConnTestInbound.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnTestInbound.kt\ncom/leadaxe/lxbox/vpn/ConnTestInbound\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
public final class ConnTestInbound {
   @NotNull
   public static final ConnTestInbound INSTANCE = new ConnTestInbound();
   @NotNull
   public static final String TUN = "tun-in";
   @NotNull
   public static final String MIXED = "mixed-in";
   @NotNull
   public static final String ANY_APP_PACKAGE = "lxbox.connection-test.any-app";

   private ConnTestInbound() {
   }

   @NotNull
   public final String forHasTun(boolean hasTun) {
      return hasTun ? "tun-in" : "mixed-in";
   }

   @NotNull
   public final String current(@NotNull Context context) {
      Intrinsics.checkNotNullParameter(context, "context");
      return this.forHasTun(BootReceiver.Companion.hasTun(context));
   }

   @NotNull
   public final String packageFor(@NotNull String chosen) {
      Intrinsics.checkNotNullParameter(chosen, "chosen");
      CharSequence var2 = chosen;
      Object var10000;
      if (var2.length() == 0) {
         int $i$a$_ifEmpty_ConnTestInbound$packageFor$1_1_32_0 = 0;
         var10000 = "lxbox.connection-test.any-app";
      } else {
         var10000 = var2;
      }

      return (String)var10000;
   }
}
