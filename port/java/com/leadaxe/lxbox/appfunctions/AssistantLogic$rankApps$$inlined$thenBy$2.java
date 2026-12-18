package com.leadaxe.lxbox.appfunctions;

import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n+ 2 AssistantLogic.kt\ncom/leadaxe/lxbox/appfunctions/AssistantLogic\n*L\n1#1,328:1\n268#2:329\n*E\n"})
public final class AssistantLogic$rankApps$$inlined$thenBy$2<T> implements Comparator {
   // $VF: synthetic field
   final Comparator $this_thenBy;

   public AssistantLogic$rankApps$$inlined$thenBy$2(Comparator $receiver) {
      this.$this_thenBy = $receiver;
   }

   @Override
   public final int compare(T a, T b) {
      int previousCompare = this.$this_thenBy.compare(a, b);
      int var10000;
      if (previousCompare != 0) {
         var10000 = previousCompare;
      } else {
         Pair it_1 = (Pair)a;
         int $i$a$_thenBy_AssistantLogic$rankApps$sorted$3_1_145_0 = 0;
         Comparable var9 = (Comparable)it_1.getFirst();
         it_1 = (Pair)b;
         Comparable var6 = var9;
         $i$a$_thenBy_AssistantLogic$rankApps$sorted$3_1_145_0 = 0;
         var10000 = ComparisonsKt.compareValues(var6, (Comparable)it_1.getFirst());
      }

      return var10000;
   }
}
