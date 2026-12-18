package com.leadaxe.lxbox.vpn;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ClipMessage {
   private final long id;
   private final boolean out;
   @NotNull
   private final String kind;
   @NotNull
   private final String text;
   private final long atMs;
   @NotNull
   private final String status;
   @Nullable
   private final String error;

   public ClipMessage(long id, boolean out, @NotNull String kind, @NotNull String text, long atMs, @NotNull String status, @Nullable String error) {

super();
      Intrinsics.checkNotNullParameter(kind, "kind");
      Intrinsics.checkNotNullParameter(text, "text");
      Intrinsics.checkNotNullParameter(status, "status");

      this.id = id;
      this.out = out;
      this.kind = kind;
      this.text = text;
      this.atMs = atMs;
      this.status = status;
      this.error = error;
   }

   // $VF: synthetic method
   public ClipMessage(long var1, boolean var3, String var4, String var5, long var6, String var8, String var9, int var10, DefaultConstructorMarker var11) {

      if ((var10 & 32) != 0) {
this(var1, var3, var4, var5, var6, var8, var9);
         var8 = "";
      }

      if ((var10 & 64) != 0) {
         var9 = null;
      }

   }

   public final long getId() {
      return this.id;
   }

   public final boolean getOut() {
      return this.out;
   }

   @NotNull
   public final String getKind() {
      return this.kind;
   }

   @NotNull
   public final String getText() {
      return this.text;
   }

   public final long getAtMs() {
      return this.atMs;
   }

   @NotNull
   public final String getStatus() {
      return this.status;
   }

   @Nullable
   public final String getError() {
      return this.error;
   }

   public final long component1() {
      return this.id;
   }

   public final boolean component2() {
      return this.out;
   }

   @NotNull
   public final String component3() {
      return this.kind;
   }

   @NotNull
   public final String component4() {
      return this.text;
   }

   public final long component5() {
      return this.atMs;
   }

   @NotNull
   public final String component6() {
      return this.status;
   }

   @Nullable
   public final String component7() {
      return this.error;
   }

   @NotNull
   public final ClipMessage copy(long id, boolean out, @NotNull String kind, @NotNull String text, long atMs, @NotNull String status, @Nullable String error) {
      Intrinsics.checkNotNullParameter(kind, "kind");
      Intrinsics.checkNotNullParameter(text, "text");
      Intrinsics.checkNotNullParameter(status, "status");
      return new ClipMessage(id, out, kind, text, atMs, status, error);
   }

   // $VF: synthetic method
   public static ClipMessage copy$default(
      ClipMessage var0, long var1, boolean var3, String var4, String var5, long var6, String var8, String var9, int var10, Object var11
   ) {
      if ((var10 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var10 & 2) != 0) {
         var3 = var0.out;
      }

      if ((var10 & 4) != 0) {
         var4 = var0.kind;
      }

      if ((var10 & 8) != 0) {
         var5 = var0.text;
      }

      if ((var10 & 16) != 0) {
         var6 = var0.atMs;
      }

      if ((var10 & 32) != 0) {
         var8 = var0.status;
      }

      if ((var10 & 64) != 0) {
         var9 = var0.error;
      }

      return var0.copy(var1, var3, var4, var5, var6, var8, var9);
   }

   @NotNull
   @Override
   public String toString() {
      return "ClipMessage(id="
         + this.id
         + ", out="
         + this.out
         + ", kind="
         + this.kind
         + ", text="
         + this.text
         + ", atMs="
         + this.atMs
         + ", status="
         + this.status
         + ", error="
         + this.error
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Long.hashCode(this.id);
      result = result * 31 + Boolean.hashCode(this.out);
      result = result * 31 + this.kind.hashCode();
      result = result * 31 + this.text.hashCode();
      result = result * 31 + Long.hashCode(this.atMs);
      result = result * 31 + this.status.hashCode();
      return result * 31 + (this.error == null ? 0 : this.error.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ClipMessage var2)) {
         return false;
      } else if (this.id != var2.id) {
         return false;
      } else if (this.out != var2.out) {
         return false;
      } else if (!Intrinsics.areEqual(this.kind, var2.kind)) {
         return false;
      } else if (!Intrinsics.areEqual(this.text, var2.text)) {
         return false;
      } else if (this.atMs != var2.atMs) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.status, var2.status) ? false : Intrinsics.areEqual(this.error, var2.error);
      }
   }
}
