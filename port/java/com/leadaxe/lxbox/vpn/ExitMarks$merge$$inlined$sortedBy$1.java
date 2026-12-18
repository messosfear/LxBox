package com.leadaxe.lxbox.vpn;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 ExitMarks.kt\ncom/leadaxe/lxbox/vpn/ExitMarks\n*L\n1#1,328:1\n133#2:329\n*E\n"})
public final class ExitMarks$merge$$inlined$sortedBy$1<T> implements Comparator {
   @Override
   public final int compare(T a, T b) {
      JSONObject it_1 = (JSONObject)a;
      int $i$a$_sortedBy_ExitMarks$merge$2_1_102_0 = 0;
      Comparable var10000 = it_1.optLong("timestamp");
      it_1 = (JSONObject)b;
      Comparable var5 = var10000;
      $i$a$_sortedBy_ExitMarks$merge$2_1_102_0 = 0;
      return ComparisonsKt.compareValues(var5, it_1.optLong("timestamp"));
   }
}
