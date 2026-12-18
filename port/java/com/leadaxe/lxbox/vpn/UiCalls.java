package com.leadaxe.lxbox.vpn;

import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class UiCalls {
   @NotNull
   public static final UiCalls INSTANCE = new UiCalls();
   public static final long ACK_TIMEOUT_MS = 2000L;
   @NotNull
   private static final PendingCalls<UiCalls.Reply> pending = new PendingCalls<>();

   private UiCalls() {
   }

   public final boolean getAvailable() {
      return UiPresence.INSTANCE.isAttached() && BgEventPipe.INSTANCE.getConnected();
   }

   @Nullable
   public final Object invoke(
      @NotNull String param1, @NotNull Map<String, ? extends Object> param2, long param3, long param5, @NotNull Continuation<? super UiCalls.Outcome> param7
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1064)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:565)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 000: aload 7
      // 002: instanceof com/leadaxe/lxbox/vpn/UiCalls$invoke$1
      // 005: ifeq 029
      // 008: aload 7
      // 00a: checkcast com/leadaxe/lxbox/vpn/UiCalls$invoke$1
      // 00d: astore 16
      // 00f: aload 16
      // 011: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.label I
      // 014: ldc -2147483648
      // 016: iand
      // 017: ifeq 029
      // 01a: aload 16
      // 01c: dup
      // 01d: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.label I
      // 020: ldc -2147483648
      // 022: isub
      // 023: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.label I
      // 026: goto 035
      // 029: new com/leadaxe/lxbox/vpn/UiCalls$invoke$1
      // 02c: dup
      // 02d: aload 0
      // 02e: aload 7
      // 030: invokespecial com/leadaxe/lxbox/vpn/UiCalls$invoke$1.<init> (Lcom/leadaxe/lxbox/vpn/UiCalls;Lkotlin/coroutines/Continuation;)V
      // 033: astore 16
      // 035: aload 16
      // 037: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.result Ljava/lang/Object;
      // 03a: astore 15
      // 03c: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03f: astore 17
      // 041: aload 16
      // 043: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.label I
      // 046: tableswitch 531 0 2 26 237 411
      // 060: aload 15
      // 062: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 065: aload 0
      // 066: invokevirtual com/leadaxe/lxbox/vpn/UiCalls.getAvailable ()Z
      // 069: ifne 070
      // 06c: getstatic com/leadaxe/lxbox/vpn/UiCalls$Outcome$NotDelivered.INSTANCE Lcom/leadaxe/lxbox/vpn/UiCalls$Outcome$NotDelivered;
      // 06f: areturn
      // 070: getstatic com/leadaxe/lxbox/vpn/UiCalls.pending Lcom/leadaxe/lxbox/vpn/PendingCalls;
      // 073: invokevirtual com/leadaxe/lxbox/vpn/PendingCalls.open ()Lkotlin/Pair;
      // 076: astore 8
      // 078: aload 8
      // 07a: invokevirtual kotlin/Pair.component1 ()Ljava/lang/Object;
      // 07d: checkcast java/lang/Number
      // 080: invokevirtual java/lang/Number.longValue ()J
      // 083: lstore 9
      // 085: aload 8
      // 087: invokevirtual kotlin/Pair.component2 ()Ljava/lang/Object;
      // 08a: checkcast com/leadaxe/lxbox/vpn/PendingCalls$Entry
      // 08d: astore 11
      // 08f: nop
      // 090: getstatic com/leadaxe/lxbox/vpn/BgEventPipe.INSTANCE Lcom/leadaxe/lxbox/vpn/BgEventPipe;
      // 093: ldc "!call"
      // 095: bipush 3
      // 096: anewarray 79
      // 099: astore 13
      // 09b: aload 13
      // 09d: bipush 0
      // 09e: ldc "id"
      // 0a0: lload 9
      // 0a2: invokestatic kotlin/coroutines/jvm/internal/Boxing.boxLong (J)Ljava/lang/Long;
      // 0a5: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
      // 0a8: aastore
      // 0a9: aload 13
      // 0ab: bipush 1
      // 0ac: ldc "method"
      // 0ae: aload 1
      // 0af: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
      // 0b2: aastore
      // 0b3: aload 13
      // 0b5: bipush 2
      // 0b6: ldc "args"
      // 0b8: aload 2
      // 0b9: invokestatic kotlin/TuplesKt.to (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
      // 0bc: aastore
      // 0bd: aload 13
      // 0bf: invokestatic kotlin/collections/MapsKt.mapOf ([Lkotlin/Pair;)Ljava/util/Map;
      // 0c2: invokevirtual com/leadaxe/lxbox/vpn/BgEventPipe.reliable (Ljava/lang/String;Ljava/lang/Object;)Z
      // 0c5: istore 12
      // 0c7: iload 12
      // 0c9: ifne 0dc
      // 0cc: getstatic com/leadaxe/lxbox/vpn/UiCalls$Outcome$NotDelivered.INSTANCE Lcom/leadaxe/lxbox/vpn/UiCalls$Outcome$NotDelivered;
      // 0cf: astore 13
      // 0d1: getstatic com/leadaxe/lxbox/vpn/UiCalls.pending Lcom/leadaxe/lxbox/vpn/PendingCalls;
      // 0d4: lload 9
      // 0d6: invokevirtual com/leadaxe/lxbox/vpn/PendingCalls.close (J)V
      // 0d9: aload 13
      // 0db: areturn
      // 0dc: lload 5
      // 0de: new com/leadaxe/lxbox/vpn/UiCalls$invoke$2
      // 0e1: dup
      // 0e2: aload 11
      // 0e4: aconst_null
      // 0e5: invokespecial com/leadaxe/lxbox/vpn/UiCalls$invoke$2.<init> (Lcom/leadaxe/lxbox/vpn/PendingCalls$Entry;Lkotlin/coroutines/Continuation;)V
      // 0e8: checkcast kotlin/jvm/functions/Function2
      // 0eb: aload 16
      // 0ed: aload 16
      // 0ef: aload 1
      // 0f0: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 0f3: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.L$0 Ljava/lang/Object;
      // 0f6: aload 16
      // 0f8: aload 2
      // 0f9: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 0fc: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.L$1 Ljava/lang/Object;
      // 0ff: aload 16
      // 101: aload 11
      // 103: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.L$2 Ljava/lang/Object;
      // 106: aload 16
      // 108: lload 3
      // 109: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.J$0 J
      // 10c: aload 16
      // 10e: lload 5
      // 110: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.J$1 J
      // 113: aload 16
      // 115: lload 9
      // 117: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.J$2 J
      // 11a: aload 16
      // 11c: iload 12
      // 11e: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.Z$0 Z
      // 121: aload 16
      // 123: bipush 1
      // 124: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.label I
      // 127: invokestatic kotlinx/coroutines/TimeoutKt.withTimeoutOrNull (JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 12a: dup
      // 12b: aload 17
      // 12d: if_acmpne 172
      // 130: aload 17
      // 132: areturn
      // 133: aload 16
      // 135: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.Z$0 Z
      // 138: istore 12
      // 13a: aload 16
      // 13c: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.J$2 J
      // 13f: lstore 9
      // 141: aload 16
      // 143: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.J$1 J
      // 146: lstore 5
      // 148: aload 16
      // 14a: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.J$0 J
      // 14d: lstore 3
      // 14e: aload 16
      // 150: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.L$2 Ljava/lang/Object;
      // 153: checkcast com/leadaxe/lxbox/vpn/PendingCalls$Entry
      // 156: astore 11
      // 158: aload 16
      // 15a: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.L$1 Ljava/lang/Object;
      // 15d: checkcast java/util/Map
      // 160: astore 2
      // 161: aload 16
      // 163: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.L$0 Ljava/lang/Object;
      // 166: checkcast java/lang/String
      // 169: astore 1
      // 16a: nop
      // 16b: aload 15
      // 16d: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 170: aload 15
      // 172: checkcast kotlin/Unit
      // 175: ifnonnull 188
      // 178: getstatic com/leadaxe/lxbox/vpn/UiCalls$Outcome$NotDelivered.INSTANCE Lcom/leadaxe/lxbox/vpn/UiCalls$Outcome$NotDelivered;
      // 17b: astore 14
      // 17d: getstatic com/leadaxe/lxbox/vpn/UiCalls.pending Lcom/leadaxe/lxbox/vpn/PendingCalls;
      // 180: lload 9
      // 182: invokevirtual com/leadaxe/lxbox/vpn/PendingCalls.close (J)V
      // 185: aload 14
      // 187: areturn
      // 188: lload 3
      // 189: new com/leadaxe/lxbox/vpn/UiCalls$invoke$reply$1
      // 18c: dup
      // 18d: aload 11
      // 18f: aconst_null
      // 190: invokespecial com/leadaxe/lxbox/vpn/UiCalls$invoke$reply$1.<init> (Lcom/leadaxe/lxbox/vpn/PendingCalls$Entry;Lkotlin/coroutines/Continuation;)V
      // 193: checkcast kotlin/jvm/functions/Function2
      // 196: aload 16
      // 198: aload 16
      // 19a: aload 1
      // 19b: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 19e: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.L$0 Ljava/lang/Object;
      // 1a1: aload 16
      // 1a3: aload 2
      // 1a4: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 1a7: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.L$1 Ljava/lang/Object;
      // 1aa: aload 16
      // 1ac: aload 11
      // 1ae: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 1b1: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.L$2 Ljava/lang/Object;
      // 1b4: aload 16
      // 1b6: lload 3
      // 1b7: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.J$0 J
      // 1ba: aload 16
      // 1bc: lload 5
      // 1be: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.J$1 J
      // 1c1: aload 16
      // 1c3: lload 9
      // 1c5: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.J$2 J
      // 1c8: aload 16
      // 1ca: iload 12
      // 1cc: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.Z$0 Z
      // 1cf: aload 16
      // 1d1: bipush 2
      // 1d2: putfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.label I
      // 1d5: invokestatic kotlinx/coroutines/TimeoutKt.withTimeoutOrNull (JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 1d8: dup
      // 1d9: aload 17
      // 1db: if_acmpne 220
      // 1de: aload 17
      // 1e0: areturn
      // 1e1: aload 16
      // 1e3: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.Z$0 Z
      // 1e6: istore 12
      // 1e8: aload 16
      // 1ea: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.J$2 J
      // 1ed: lstore 9
      // 1ef: aload 16
      // 1f1: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.J$1 J
      // 1f4: lstore 5
      // 1f6: aload 16
      // 1f8: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.J$0 J
      // 1fb: lstore 3
      // 1fc: aload 16
      // 1fe: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.L$2 Ljava/lang/Object;
      // 201: checkcast com/leadaxe/lxbox/vpn/PendingCalls$Entry
      // 204: astore 11
      // 206: aload 16
      // 208: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.L$1 Ljava/lang/Object;
      // 20b: checkcast java/util/Map
      // 20e: astore 2
      // 20f: aload 16
      // 211: getfield com/leadaxe/lxbox/vpn/UiCalls$invoke$1.L$0 Ljava/lang/Object;
      // 214: checkcast java/lang/String
      // 217: astore 1
      // 218: nop
      // 219: aload 15
      // 21b: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 21e: aload 15
      // 220: checkcast com/leadaxe/lxbox/vpn/UiCalls$Reply
      // 223: astore 13
      // 225: aload 13
      // 227: ifnonnull 233
      // 22a: getstatic com/leadaxe/lxbox/vpn/UiCalls$Outcome$TimedOut.INSTANCE Lcom/leadaxe/lxbox/vpn/UiCalls$Outcome$TimedOut;
      // 22d: checkcast com/leadaxe/lxbox/vpn/UiCalls$Outcome
      // 230: goto 23f
      // 233: new com/leadaxe/lxbox/vpn/UiCalls$Outcome$Answered
      // 236: dup
      // 237: aload 13
      // 239: invokespecial com/leadaxe/lxbox/vpn/UiCalls$Outcome$Answered.<init> (Lcom/leadaxe/lxbox/vpn/UiCalls$Reply;)V
      // 23c: checkcast com/leadaxe/lxbox/vpn/UiCalls$Outcome
      // 23f: astore 14
      // 241: getstatic com/leadaxe/lxbox/vpn/UiCalls.pending Lcom/leadaxe/lxbox/vpn/PendingCalls;
      // 244: lload 9
      // 246: invokevirtual com/leadaxe/lxbox/vpn/PendingCalls.close (J)V
      // 249: aload 14
      // 24b: areturn
      // 24c: astore 13
      // 24e: getstatic com/leadaxe/lxbox/vpn/UiCalls.pending Lcom/leadaxe/lxbox/vpn/PendingCalls;
      // 251: lload 9
      // 253: invokevirtual com/leadaxe/lxbox/vpn/PendingCalls.close (J)V
      // 256: aload 13
      // 258: athrow
      // 259: new java/lang/IllegalStateException
      // 25c: dup
      // 25d: ldc "call to 'resume' before 'invoke' with coroutine"
      // 25f: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 262: athrow
   }

   // $VF: synthetic method
   public static Object invoke$default(UiCalls var0, String var1, Map var2, long var3, long var5, Continuation var7, int var8, Object var9) {
      if ((var8 & 8) != 0) {
         var5 = 2000L;
      }

      return var0.invoke(var1, var2, var3, var5, var7);
   }

   public final void onAck(long id) {
      pending.ack(id);
   }

   public final void onReply(long id, @NotNull String kind, @Nullable Object value, @Nullable String code, @Nullable String message) {
      Intrinsics.checkNotNullParameter(kind, "kind");
      PendingCalls var10000 = pending;
      UiCalls.Reply var10002;
      if (Intrinsics.areEqual(kind, "ok")) {
         var10002 = new UiCalls.Reply.Ok(value);
      } else if (Intrinsics.areEqual(kind, "error")) {
         UiCalls.Reply.Error var8;
         String var10004 = code;
         if (code == null) {
            var10004 = "error";
         }

         var8 = new UiCalls.Reply.Error(var10004, message);
         var10002 = var8;
      } else {
         var10002 = UiCalls.Reply.NotImplemented.INSTANCE;
      }

      var10000.complete(id, var10002);
   }

      public abstract static sealed class Outcome permits UiCalls.Outcome.Answered, UiCalls.Outcome.NotDelivered, UiCalls.Outcome.TimedOut {
      private Outcome() {
      }

      // $VF: synthetic method
      public Outcome(DefaultConstructorMarker $constructor_marker) {

this();

      }

            public static final class Answered extends UiCalls.Outcome {
         @NotNull
         private final UiCalls.Reply reply;

         public Answered(@NotNull UiCalls.Reply reply) {

super(null);
            Intrinsics.checkNotNullParameter(reply, "reply");

            this.reply = reply;
         }

         @NotNull
         public final UiCalls.Reply getReply() {
            return this.reply;
         }

         @NotNull
         public final UiCalls.Reply component1() {
            return this.reply;
         }

         @NotNull
         public final UiCalls.Outcome.Answered copy(@NotNull UiCalls.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            return new UiCalls.Outcome.Answered(reply);
         }

         // $VF: synthetic method
         public static UiCalls.Outcome.Answered copy$default(UiCalls.Outcome.Answered var0, UiCalls.Reply var1, int var2, Object var3) {
            if ((var2 & 1) != 0) {
               var1 = var0.reply;
            }

            return var0.copy(var1);
         }

         @NotNull
         @Override
         public String toString() {
            return "Answered(reply=" + this.reply + ")";
         }

         @Override
         public int hashCode() {
            return this.reply.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof UiCalls.Outcome.Answered var2) ? false : Intrinsics.areEqual(this.reply, var2.reply);
            }
         }
      }

            public static final class NotDelivered extends UiCalls.Outcome {
         @NotNull
         public static final UiCalls.Outcome.NotDelivered INSTANCE = new UiCalls.Outcome.NotDelivered();

         private NotDelivered() {

super(null);

         }
      }

            public static final class TimedOut extends UiCalls.Outcome {
         @NotNull
         public static final UiCalls.Outcome.TimedOut INSTANCE = new UiCalls.Outcome.TimedOut();

         private TimedOut() {

super(null);

         }
      }
   }

      public abstract static sealed class Reply permits UiCalls.Reply.Error, UiCalls.Reply.NotImplemented, UiCalls.Reply.Ok {
      private Reply() {
      }

      // $VF: synthetic method
      public Reply(DefaultConstructorMarker $constructor_marker) {

this();

      }

            public static final class Error extends UiCalls.Reply {
         @NotNull
         private final String code;
         @Nullable
         private final String message;

         public Error(@NotNull String code, @Nullable String message) {

super(null);
            Intrinsics.checkNotNullParameter(code, "code");

            this.code = code;
            this.message = message;
         }

         @NotNull
         public final String getCode() {
            return this.code;
         }

         @Nullable
         public final String getMessage() {
            return this.message;
         }

         @NotNull
         public final String component1() {
            return this.code;
         }

         @Nullable
         public final String component2() {
            return this.message;
         }

         @NotNull
         public final UiCalls.Reply.Error copy(@NotNull String code, @Nullable String message) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new UiCalls.Reply.Error(code, message);
         }

         // $VF: synthetic method
         public static UiCalls.Reply.Error copy$default(UiCalls.Reply.Error var0, String var1, String var2, int var3, Object var4) {
            if ((var3 & 1) != 0) {
               var1 = var0.code;
            }

            if ((var3 & 2) != 0) {
               var2 = var0.message;
            }

            return var0.copy(var1, var2);
         }

         @NotNull
         @Override
         public String toString() {
            return "Error(code=" + this.code + ", message=" + this.message + ")";
         }

         @Override
         public int hashCode() {
            int result = this.code.hashCode();
            return result * 31 + (this.message == null ? 0 : this.message.hashCode());
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else if (!(other instanceof UiCalls.Reply.Error var2)) {
               return false;
            } else {
               return !Intrinsics.areEqual(this.code, var2.code) ? false : Intrinsics.areEqual(this.message, var2.message);
            }
         }
      }

            public static final class NotImplemented extends UiCalls.Reply {
         @NotNull
         public static final UiCalls.Reply.NotImplemented INSTANCE = new UiCalls.Reply.NotImplemented();

         private NotImplemented() {

super(null);

         }
      }

            public static final class Ok extends UiCalls.Reply {
         @Nullable
         private final Object value;

         public Ok(@Nullable Object value) {

super(null);

            this.value = value;
         }

         @Nullable
         public final Object getValue() {
            return this.value;
         }

         @Nullable
         public final Object component1() {
            return this.value;
         }

         @NotNull
         public final UiCalls.Reply.Ok copy(@Nullable Object value) {
            return new UiCalls.Reply.Ok(value);
         }

         // $VF: synthetic method
         public static UiCalls.Reply.Ok copy$default(UiCalls.Reply.Ok var0, Object var1, int var2, Object var3) {
            if ((var2 & 1) != 0) {
               var1 = var0.value;
            }

            return var0.copy(var1);
         }

         @NotNull
         @Override
         public String toString() {
            return "Ok(value=" + this.value + ")";
         }

         @Override
         public int hashCode() {
            return this.value == null ? 0 : this.value.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof UiCalls.Reply.Ok var2) ? false : Intrinsics.areEqual(this.value, var2.value);
            }
         }
      }
   }
}
