package com.leadaxe.lxbox.vpn;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class AutomationCache {
   @NotNull
   public static final AutomationCache INSTANCE = new AutomationCache();
   @NotNull
   public static final String PREF_NAME = "lxbox_automation";
   @NotNull
   public static final String KEY_ACTIVE_NODE = "active_node";
   @NotNull
   public static final String KEY_ACTIVE_GROUP = "active_group";
   @NotNull
   public static final String KEY_ALL_NODES = "all_nodes";
   @NotNull
   public static final String KEY_ALL_GROUPS = "all_groups";

   private AutomationCache() {
   }

   @NotNull
   public final SharedPreferences prefs(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      SharedPreferences var10000 = ctx.getSharedPreferences("lxbox_automation", 0);
      Intrinsics.checkNotNullExpressionValue(var10000, "getSharedPreferences(...)");
      return var10000;
   }
}
