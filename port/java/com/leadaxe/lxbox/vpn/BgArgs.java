package com.leadaxe.lxbox.vpn;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBgCcMethods.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BgCcMethods.kt\ncom/leadaxe/lxbox/vpn/BgArgs\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,396:1\n812#2,12:397\n*S KotlinDebug\n*F\n+ 1 BgCcMethods.kt\ncom/leadaxe/lxbox/vpn/BgArgs\n*L\n18#1:397,12\n*E\n"})
public final class BgArgs {
   @Nullable
   private final Map<?, ?> m;

   public BgArgs(@Nullable Map<?, ?> m) {
      this.m = m;
   }

   @Nullable
   public final <T> T get(@NotNull String key) {
      Intrinsics.checkNotNullParameter(key, "key");
      Object var10000 = this.m != null ? this.m.get(key) : null;
      if (var10000 == null) {
         var10000 = null;
      }

      return (T)var10000;
   }

   public final boolean bool(@NotNull String key, boolean def) {
      Intrinsics.checkNotNullParameter(key, "key");
      Object var3 = this.m != null ? this.m.get(key) : null;
      return (var3 instanceof Boolean ? (Boolean)var3 : null) != null ? var3 instanceof Boolean ? (Boolean)var3 : null : def;
   }

   @NotNull
   public final String str(@NotNull String key, @NotNull String def) {
      Intrinsics.checkNotNullParameter(key, "key");
      Intrinsics.checkNotNullParameter(def, "def");
      Object var3 = this.m != null ? this.m.get(key) : null;
      String var10000 = var3 instanceof String ? (String)var3 : null;
      if ((var3 instanceof String ? (String)var3 : null) == null) {
         var10000 = def;
      }

      return var10000;
   }

   // $VF: synthetic method
   public static String str$default(BgArgs var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = "";
      }

      return var0.str(var1, var2);
   }

   public final int intValue(@NotNull String key, int def) {
      Intrinsics.checkNotNullParameter(key, "key");
      Object var3 = this.m != null ? this.m.get(key) : null;
      return (var3 instanceof Number ? (Number)var3 : null) != null ? (var3 instanceof Number ? (Number)var3 : null).intValue() : def;
   }

   public final long longValue(@NotNull String key, long def) {
      Intrinsics.checkNotNullParameter(key, "key");
      Object var4 = this.m != null ? this.m.get(key) : null;
      return (var4 instanceof Number ? (Number)var4 : null) != null ? (var4 instanceof Number ? (Number)var4 : null).longValue() : def;
   }

   @NotNull
   public final List<String> strings(@NotNull String key) {
      Intrinsics.checkNotNullParameter(key, "key");
      Object var2 = this.m != null ? this.m.get(key) : null;
      List var10000 = var2 instanceof List ? (List)var2 : null;
      if ((var2 instanceof List ? (List)var2 : null) != null) {
         Iterable $this$filterIsInstance_1 = var10000;
         int $i$f$filterIsInstance_1_18 = 0;
         var destination_2 = new ArrayList();
         int $i$f$filterIsInstanceTo_2_397 = 0;

         for (Object element_2 : $this$filterIsInstance_1) {
            if (element_2 instanceof String) {
               destination_2.add(element_2);
            }
         }

         var10000 = (List)destination_2;
      } else {
         var10000 = CollectionsKt.emptyList();
      }

      return var10000;
   }
}
