package com.leadaxe.lxbox.vpn;

import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TaildropShareActivity.kt\ncom/leadaxe/lxbox/vpn/TaildropShareActivity$Companion\n*L\n1#1,328:1\n156#2:329\n*E\n"})
public final class TaildropShareActivity$Companion$taildropTargets$$inlined$sortedBy$1<T> implements Comparator {
   @Override
   public final int compare(T a, T b) {
      Map it_1 = (Map)a;
      int $i$a$_sortedBy_TaildropShareActivity$Companion$taildropTargets$3_1_102_0 = 0;
      Object var10000 = it_1.get("host_name");
      if (var10000 == null) {
         var10000 = "";
      }

      var10000 = String.valueOf(var10000).toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
      var10000 = (Comparable)var10000;
      it_1 = (Map)b;
      Comparable var5 = (Comparable)var10000;
      $i$a$_sortedBy_TaildropShareActivity$Companion$taildropTargets$3_1_102_0 = 0;
      var10000 = it_1.get("host_name");
      if (var10000 == null) {
         var10000 = "";
      }

      var10000 = String.valueOf(var10000).toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
      return ComparisonsKt.compareValues(var5, (Comparable)var10000);
   }
}
