package com.leadaxe.lxbox.vpn;

import io.nekohasekai.libbox.GetURLRedirect;
import io.nekohasekai.libbox.GetURLRedirectIterator;
import io.nekohasekai.libbox.GetURLResult;
import io.nekohasekai.libbox.HTTPHeader;
import io.nekohasekai.libbox.HTTPHeaderIterator;
import io.nekohasekai.libbox.HTTPHeaders;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBoxCommandClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxCommandClient.kt\ncom/leadaxe/lxbox/vpn/BoxCommandClientKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1750:1\n1642#2,10:1751\n1915#2:1761\n812#2,12:1762\n1916#2:1775\n1652#2:1776\n1#3:1774\n*S KotlinDebug\n*F\n+ 1 BoxCommandClient.kt\ncom/leadaxe/lxbox/vpn/BoxCommandClientKt\n*L\n1704#1:1751,10\n1704#1:1761\n1705#1:1762,12\n1704#1:1775\n1704#1:1776\n1704#1:1774\n*E\n"})
public final class BoxCommandClientKt {
   @Nullable
   public static final HTTPHeaders userAgentHeaders(@NotNull String userAgent, @NotNull List<? extends List<String>> extra) {
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(extra, "extra");
      HTTPHeaders var10000;
      if (StringsKt.isBlank(userAgent) && extra.isEmpty()) {
         var10000 = null;
      } else {
         HTTPHeaders var2 = new HTTPHeaders();
         BoxCommandClientKt $this$userAgentHeaders_u24lambda_u240_1 = (BoxCommandClientKt)var2;
         int $i$a$_apply_BoxCommandClientKt$userAgentHeaders$1_1_1696_0 = 0;
         if (!StringsKt.isBlank(userAgent)) {
            var2.add("User-Agent", userAgent);
         }

         for (List h_1 : extra) {
            if (h_1.size() == 2 && !StringsKt.isBlank((CharSequence)h_1.get(0))) {
               $this$userAgentHeaders_u24lambda_u240_1.add((String)h_1.get(0), (String)h_1.get(1));
            }
         }

         var10000 = var2;
      }

      return var10000;
   }

   // $VF: synthetic method
   public static HTTPHeaders userAgentHeaders$default(String var0, List var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         var1 = CollectionsKt.emptyList();
      }

      return userAgentHeaders(var0, var1);
   }

   @NotNull
   public static final List<List<String>> headerPairsArg(@Nullable Object v) {
      List var10000 = v instanceof List ? (List)v : null;
      if ((v instanceof List ? (List)v : null) != null) {
         Iterable $this$mapNotNull_1 = var10000;
         int $i$f$mapNotNull_1_1704 = 0;
         var destination_2 = new ArrayList();
         int $i$f$mapNotNullTo_2_1751 = 0;
         int $i$f$forEach_3_1760 = 0;

         for (Object element_3 : $this$mapNotNull_1) {
            int $i$a$_forEach_CollectionsKt___CollectionsKt$mapNotNullTo$1_4_1761_2 = 0;
            int $i$a$_mapNotNull_BoxCommandClientKt$headerPairsArg$1_6_1760_0 = 0;
            var10000 = element_3 instanceof List ? (List)element_3 : null;
            if ((element_3 instanceof List ? (List)element_3 : null) == null) {
               var10000 = null;
            } else {
               Iterable $this$filterIsInstance_7 = var10000;
               int $i$f$filterIsInstance_7_1705 = 0;
               var destination_8 = new ArrayList();
               int $i$f$filterIsInstanceTo_8_1762 = 0;

               for (Object element_8 : $this$filterIsInstance_7) {
                  if (element_8 instanceof String) {
                     destination_8.add(element_8);
                  }
               }

               var10000 = (List)destination_8;
            }

            List l_6 = var10000;
            var10000 = l_6 != null && l_6.size() == 2 ? l_6 : null;
            if (var10000 != null) {
               Object it_4 = var10000;
               int $i$a$_let_CollectionsKt___CollectionsKt$mapNotNullTo$1$1_5_1774_4 = 0;
               destination_2.add(it_4);
            }
         }

         var10000 = (List)destination_2;
      } else {
         var10000 = CollectionsKt.emptyList();
      }

      return var10000;
   }

   @NotNull
   public static final List<List<String>> httpHeaderPairs(@Nullable HTTPHeaderIterator it) {
      ArrayList out = new ArrayList();

      while (it != null && it.hasNext()) {
         HTTPHeader var10000 = it.next();
         if (var10000 != null) {
            HTTPHeader h = var10000;
            String[] var3 = new String[2];
            String var10003 = h.key();
            if (var10003 == null) {
               var10003 = "";
            }

            var3[0] = var10003;
            var10003 = h.value();
            if (var10003 == null) {
               var10003 = "";
            }

            var3[1] = var10003;
            out.add(CollectionsKt.listOf(var3));
         }
      }

      return out;
   }

   @NotNull
   public static final Map<String, Object> getUrlResultMap(@NotNull GetURLResult r) {
      Intrinsics.checkNotNullParameter(r, "r");
      ArrayList redirects = new ArrayList();
      GetURLRedirectIterator ri = r.redirects();

      while (ri != null && ri.hasNext()) {
         GetURLRedirect var10000 = ri.next();
         if (var10000 != null) {
            GetURLRedirect hop = var10000;
            Pair[] var4 = new Pair[5];
            String var10004 = hop.link();
            if (var10004 == null) {
               var10004 = "";
            }

            var4[0] = TuplesKt.to("link", var10004);
            var4[1] = TuplesKt.to("status", hop.status());
            var10004 = hop.location();
            if (var10004 == null) {
               var10004 = "";
            }

            var4[2] = TuplesKt.to("location", var10004);
            var10004 = hop.remoteAddr();
            if (var10004 == null) {
               var10004 = "";
            }

            var4[3] = TuplesKt.to("remoteAddr", var10004);
            var4[4] = TuplesKt.to("headers", httpHeaderPairs(hop.headers()));
            redirects.add(MapsKt.mapOf(var4));
         }
      }

      Pair[] var5 = new Pair[]{
         TuplesKt.to("status", r.status()),
         TuplesKt.to("content", r.content()),
         TuplesKt.to("truncated", r.truncated()),
         TuplesKt.to("contentType", r.contentType()),
         TuplesKt.to("remoteAddr", r.remoteAddr()),
         TuplesKt.to("elapsedMs", r.elapsedMs()),
         TuplesKt.to("headers", httpHeaderPairs(r.headers())),
         TuplesKt.to("headersTruncated", r.headersTruncated()),
         TuplesKt.to("redirects", redirects),
         TuplesKt.to("error", "")
      };
      return MapsKt.mapOf(var5);
   }
}
