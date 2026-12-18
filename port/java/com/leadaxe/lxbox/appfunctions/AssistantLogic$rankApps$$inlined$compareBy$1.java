package com.leadaxe.lxbox.appfunctions;

import java.util.Comparator;
import java.util.Locale;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 AssistantLogic.kt\ncom/leadaxe/lxbox/appfunctions/AssistantLogic\n*L\n1#1,328:1\n266#2:329\n*E\n"})
public final class AssistantLogic$rankApps$$inlined$compareBy$1<T> implements Comparator {
   // $VF: synthetic field
   final String $q$inlined;

   public AssistantLogic$rankApps$$inlined$compareBy$1(String var1) {
      this.$q$inlined = var1;
   }

   @Override
   public final int compare(T a, T b) {
      Pair it_1 = (Pair)a;
      int $i$a$_compareBy_AssistantLogic$rankApps$sorted$1_1_102_0 = 0;
      String var10000 = ((String)it_1.getSecond()).toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
      Comparable var8 = StringsKt.startsWith(var10000, this.$q$inlined, false) ? 0 : 1;
      it_1 = (Pair)b;
      Comparable var5 = var8;
      $i$a$_compareBy_AssistantLogic$rankApps$sorted$1_1_102_0 = 0;
      var10000 = ((String)it_1.getSecond()).toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
      return ComparisonsKt.compareValues(var5, StringsKt.startsWith(var10000, this.$q$inlined, false) ? 0 : 1);
   }
}
