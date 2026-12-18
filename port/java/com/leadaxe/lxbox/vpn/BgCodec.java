package com.leadaxe.lxbox.vpn;

import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.common.StandardMethodCodec;
import java.io.File;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBgCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BgCodec.kt\ncom/leadaxe/lxbox/vpn/BgCodec\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
public final class BgCodec {
   @NotNull
   public static final BgCodec INSTANCE = new BgCodec();
   public static final int XFER_INLINE_MAX = 262144;
   @NotNull
   public static final String XFER_DIR = "bg-xfer";
   @NotNull
   public static final String XFER_PREFIX = "xfer-";

   private BgCodec() {
   }

   @NotNull
   public final File newXferFile(@NotNull File dir) {
      Intrinsics.checkNotNullParameter(dir, "dir");
      File var10000 = File.createTempFile("xfer-", ".bin", dir);
      Intrinsics.checkNotNullExpressionValue(var10000, "createTempFile(...)");
      return var10000;
   }

   @NotNull
   public final byte[] encode(@Nullable Object value) {
      ByteBuffer var10000 = StandardMessageCodec.INSTANCE.encodeMessage(value);
      if (var10000 == null) {
         return new byte[]{0};
      } else {
         ByteBuffer buf = var10000;
         ((Buffer)buf).flip();
         byte[] var3 = new byte[buf.remaining()];
         int $i$a$_also_BgCodec$encode$1_1_46_0 = 0;
         buf.get(var3);
         return var3;
      }
   }

   @Nullable
   public final Object decode(@Nullable byte[] bytes) {
      return bytes != null && bytes.length != 0 ? StandardMessageCodec.INSTANCE.decodeMessage(ByteBuffer.wrap(bytes)) : null;
   }

   @NotNull
   public final byte[] encodeEventEnvelope(@Nullable Object value) {
      ByteBuffer var10000 = StandardMethodCodec.INSTANCE.encodeSuccessEnvelope(value);
      Intrinsics.checkNotNullExpressionValue(var10000, "encodeSuccessEnvelope(...)");
      ByteBuffer buf = var10000;
      ((Buffer)buf).flip();
      byte[] var3 = new byte[buf.remaining()];
      int $i$a$_also_BgCodec$encodeEventEnvelope$1_1_63_0 = 0;
      buf.get(var3);
      return var3;
   }

   @Nullable
   public final Object decodeEventEnvelope(@NotNull byte[] bytes) {
      Intrinsics.checkNotNullParameter(bytes, "bytes");
      StandardMethodCodec var10000 = StandardMethodCodec.INSTANCE;
      ByteBuffer var2 = ByteBuffer.allocateDirect(bytes.length);
      StandardMethodCodec var5 = var10000;
      int $i$a$_apply_BgCodec$decodeEventEnvelope$1_1_69_0 = 0;
      var2.put(bytes);
      ((Buffer)var2).flip();
      return var5.decodeEnvelope(var2);
   }
}
