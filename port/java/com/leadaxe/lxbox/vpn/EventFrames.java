package com.leadaxe.lxbox.vpn;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nBgCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BgCodec.kt\ncom/leadaxe/lxbox/vpn/EventFrames\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
public final class EventFrames {
   @NotNull
   public static final EventFrames INSTANCE = new EventFrames();
   public static final int MAX_FRAME = 67108864;
   @NotNull
   public static final String REPLY = "!reply";
   @NotNull
   public static final String CALL = "!call";
   @NotNull
   public static final String AUTOMATION = "!automation";

   private EventFrames() {
   }

   public final void write(@NotNull DataOutputStream out, @NotNull String stream, @NotNull byte[] payload) {
      Intrinsics.checkNotNullParameter(out, "out");
      Intrinsics.checkNotNullParameter(stream, "stream");
      Intrinsics.checkNotNullParameter(payload, "payload");
      byte[] var10000 = stream.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(var10000, "getBytes(...)");
      byte[] name = var10000;
      int var5 = name.length;
      if (1 <= var5 ? var5 >= 128 : true) {
         int $i$a$_require_EventFrames$write$1_1_92_0 = 0;
         String var7 = "bad stream name";
         throw new IllegalArgumentException(var7.toString());
      } else {
         out.writeInt(1 + name.length + payload.length);
         out.writeByte(name.length);
         out.write(name);
         out.write(payload);
      }
   }

   @NotNull
   public final Pair<String, byte[]> read(@NotNull DataInputStream input) {
      Intrinsics.checkNotNullParameter(input, "input");
      int total = input.readInt();
      if (total >= 2 && total <= 67108864) {
         int nameLen = input.readByte();
         if (nameLen >= 1 && nameLen <= total - 1) {
            byte[] payload = new byte[nameLen];
            int $i$a$_also_EventFrames$read$name$1_1_105_0 = 0;
            input.readFully(payload);
            byte[] var6 = new byte[total - 1 - nameLen];
            int $i$a$_also_EventFrames$read$payload$1_2_106_0 = 0;
            input.readFully(var6);
            return TuplesKt.to(new String(payload, Charsets.UTF_8), var6);
         } else {
            throw new EOFException("bad stream name length " + nameLen);
         }
      } else {
         throw new EOFException("bad frame length " + total);
      }
   }
}
