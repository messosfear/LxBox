package com.leadaxe.lxbox.appfunctions;

import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAssistantLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssistantLogic.kt\ncom/leadaxe/lxbox/appfunctions/TraceStage\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,545:1\n296#2,2:546\n*S KotlinDebug\n*F\n+ 1 AssistantLogic.kt\ncom/leadaxe/lxbox/appfunctions/TraceStage\n*L\n68#1:546,2\n*E\n"})
public final class TraceStage {
   private final int id;
   private final int parent;
   @NotNull
   private final String kind;
   @NotNull
   private final String subject;
   private final int result;
   @NotNull
   private final String error;
   @NotNull
   private final List<Pair<String, String>> attrs;

   public TraceStage(
      int id, int parent, @NotNull String kind, @NotNull String subject, int result, @NotNull String error, @NotNull List<Pair<String, String>> attrs
   ) {
      Intrinsics.checkNotNullParameter(kind, "kind");
      Intrinsics.checkNotNullParameter(subject, "subject");
      Intrinsics.checkNotNullParameter(error, "error");
      Intrinsics.checkNotNullParameter(attrs, "attrs");
      super();
      this.id = id;
      this.parent = parent;
      this.kind = kind;
      this.subject = subject;
      this.result = result;
      this.error = error;
      this.attrs = attrs;
   }

   public final int getId() {
      return this.id;
   }

   public final int getParent() {
      return this.parent;
   }

   @NotNull
   public final String getKind() {
      return this.kind;
   }

   @NotNull
   public final String getSubject() {
      return this.subject;
   }

   public final int getResult() {
      return this.result;
   }

   @NotNull
   public final String getError() {
      return this.error;
   }

   @NotNull
   public final List<Pair<String, String>> getAttrs() {
      return this.attrs;
   }

   @NotNull
   public final String attr(@NotNull String key) {
      Intrinsics.checkNotNullParameter(key, "key");
      Iterable $this$firstOrNull_1 = this.attrs;
      int $i$f$firstOrNull_1_68 = 0;
      Iterator var4 = $this$firstOrNull_1.iterator();

      Object var10000;
      while (true) {
         if (var4.hasNext()) {
            Object element_1 = var4.next();
            Pair it_2 = (Pair)element_1;
            int $i$a$_firstOrNull_TraceStage$attr$1_2_546_0 = 0;
            if (!Intrinsics.areEqual(it_2.getFirst(), key)) {
               continue;
            }

            var10000 = (Pair)element_1;
            break;
         }

         var10000 = null;
         break;
      }

      var10000 = var10000;
      if (var10000 != null) {
         String var9 = (String)var10000.getSecond();
         if (var9 != null) {
            return var9;
         }
      }

      return "";
   }

   public final int component1() {
      return this.id;
   }

   public final int component2() {
      return this.parent;
   }

   @NotNull
   public final String component3() {
      return this.kind;
   }

   @NotNull
   public final String component4() {
      return this.subject;
   }

   public final int component5() {
      return this.result;
   }

   @NotNull
   public final String component6() {
      return this.error;
   }

   @NotNull
   public final List<Pair<String, String>> component7() {
      return this.attrs;
   }

   @NotNull
   public final TraceStage copy(
      int id, int parent, @NotNull String kind, @NotNull String subject, int result, @NotNull String error, @NotNull List<Pair<String, String>> attrs
   ) {
      Intrinsics.checkNotNullParameter(kind, "kind");
      Intrinsics.checkNotNullParameter(subject, "subject");
      Intrinsics.checkNotNullParameter(error, "error");
      Intrinsics.checkNotNullParameter(attrs, "attrs");
      return new TraceStage(id, parent, kind, subject, result, error, attrs);
   }

   // $VF: synthetic method
   public static TraceStage copy$default(TraceStage var0, int var1, int var2, String var3, String var4, int var5, String var6, List var7, int var8, Object var9) {
      if ((var8 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var8 & 2) != 0) {
         var2 = var0.parent;
      }

      if ((var8 & 4) != 0) {
         var3 = var0.kind;
      }

      if ((var8 & 8) != 0) {
         var4 = var0.subject;
      }

      if ((var8 & 16) != 0) {
         var5 = var0.result;
      }

      if ((var8 & 32) != 0) {
         var6 = var0.error;
      }

      if ((var8 & 64) != 0) {
         var7 = var0.attrs;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7);
   }

   @NotNull
   @Override
   public String toString() {
      return "TraceStage(id="
         + this.id
         + ", parent="
         + this.parent
         + ", kind="
         + this.kind
         + ", subject="
         + this.subject
         + ", result="
         + this.result
         + ", error="
         + this.error
         + ", attrs="
         + this.attrs
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Integer.hashCode(this.id);
      result = result * 31 + Integer.hashCode(this.parent);
      result = result * 31 + this.kind.hashCode();
      result = result * 31 + this.subject.hashCode();
      result = result * 31 + Integer.hashCode(this.result);
      result = result * 31 + this.error.hashCode();
      return result * 31 + this.attrs.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof TraceStage var2)) {
         return false;
      } else if (this.id != var2.id) {
         return false;
      } else if (this.parent != var2.parent) {
         return false;
      } else if (!Intrinsics.areEqual(this.kind, var2.kind)) {
         return false;
      } else if (!Intrinsics.areEqual(this.subject, var2.subject)) {
         return false;
      } else if (this.result != var2.result) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.error, var2.error) ? false : Intrinsics.areEqual(this.attrs, var2.attrs);
      }
   }
}
