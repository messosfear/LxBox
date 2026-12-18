package com.leadaxe.lxbox.appfunctions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nLxBoxAppFunctions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LxBoxAppFunctions.kt\ncom/leadaxe/lxbox/appfunctions/LxBoxAppFunctionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,312:1\n1642#2,10:313\n1915#2:323\n1916#2:325\n1652#2:326\n1#3:324\n*S KotlinDebug\n*F\n+ 1 LxBoxAppFunctions.kt\ncom/leadaxe/lxbox/appfunctions/LxBoxAppFunctionsKt\n*L\n311#1:313,10\n311#1:323\n311#1:325\n311#1:326\n311#1:324\n*E\n"})
public final class LxBoxAppFunctionsKt {
   private static final String str(Map<String, ? extends Object> $this$str, String key) {
      Object var2 = $this$str.get(key);
      String var10000 = var2 instanceof String ? (String)var2 : null;
      if ((var2 instanceof String ? (String)var2 : null) == null) {
         var10000 = "";
      }

      return var10000;
   }

   private static final int intValue(Map<String, ? extends Object> $this$int, String key) {
      Object var2 = $this$int.get(key);
      return (var2 instanceof Number ? (Number)var2 : null) != null ? (var2 instanceof Number ? (Number)var2 : null).intValue() : 0;
   }

   private static final boolean bool(Map<String, ? extends Object> $this$bool, String key) {
      Object var2 = $this$bool.get(key);
      return (var2 instanceof Boolean ? (Boolean)var2 : null) != null ? var2 instanceof Boolean ? (Boolean)var2 : null : false;
   }

   private static final Map<String, Object> sub(Map<String, ? extends Object> $this$sub, String key) {
      Object var2 = $this$sub.get(key);
      Map var10000 = var2 instanceof Map ? (Map)var2 : null;
      if ((var2 instanceof Map ? (Map)var2 : null) == null) {
         var10000 = MapsKt.emptyMap();
      }

      return var10000;
   }

   private static final List<String> strs(Map<String, ? extends Object> $this$strs, String key) {
      Object var2 = $this$strs.get(key);
      List var10000 = var2 instanceof List ? (List)var2 : null;
      if ((var2 instanceof List ? (List)var2 : null) != null) {
         Iterable $this$mapNotNull_1 = var10000;
         int $i$f$mapNotNull_1_311 = 0;
         var destination_2 = new ArrayList();
         int $i$f$mapNotNullTo_2_313 = 0;
         int $i$f$forEach_3_322 = 0;

         for (Object element_3 : $this$mapNotNull_1) {
            int $i$a$_forEach_CollectionsKt___CollectionsKt$mapNotNullTo$1_4_323_2 = 0;
            int $i$a$_mapNotNull_LxBoxAppFunctionsKt$strs$1_6_322_0 = 0;
            String var18 = element_3 instanceof String ? (String)element_3 : null;
            if ((element_3 instanceof String ? (String)element_3 : null) != null) {
               Object it_4 = var18;
               int $i$a$_let_CollectionsKt___CollectionsKt$mapNotNullTo$1$1_5_324_4 = 0;
               destination_2.add(it_4);
            }
         }

         var10000 = (List)destination_2;
      } else {
         var10000 = CollectionsKt.emptyList();
      }

      return var10000;
   }

   // $VF: synthetic method
   public static final String access$str(Map $receiver, String key) {
      return str($receiver, key);
   }

   // $VF: synthetic method
   public static final List access$strs(Map $receiver, String key) {
      return strs($receiver, key);
   }

   // $VF: synthetic method
   public static final int access$int(Map $receiver, String key) {
      return intValue($receiver, key);
   }

   // $VF: synthetic method
   public static final boolean access$bool(Map $receiver, String key) {
      return bool($receiver, key);
   }

   // $VF: synthetic method
   public static final Map access$sub(Map $receiver, String key) {
      return sub($receiver, key);
   }
}
