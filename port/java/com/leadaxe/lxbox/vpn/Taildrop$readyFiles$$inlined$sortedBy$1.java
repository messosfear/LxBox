package com.leadaxe.lxbox.vpn;

import java.io.File;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 Taildrop.kt\ncom/leadaxe/lxbox/vpn/Taildrop\n*L\n1#1,328:1\n982#2:329\n*E\n"})
public final class Taildrop$readyFiles$$inlined$sortedBy$1<T> implements Comparator {
   @Override
   public final int compare(T a, T b) {
      File it_1 = (File)a;
      int $i$a$_sortedBy_Taildrop$readyFiles$2_1_102_0 = 0;
      Comparable var10000 = it_1.lastModified();
      it_1 = (File)b;
      Comparable var5 = var10000;
      $i$a$_sortedBy_Taildrop$readyFiles$2_1_102_0 = 0;
      return ComparisonsKt.compareValues(var5, it_1.lastModified());
   }
}
