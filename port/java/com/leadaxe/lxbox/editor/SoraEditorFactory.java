package com.leadaxe.lxbox.editor;

import android.content.Context;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SoraEditorFactory extends PlatformViewFactory {
   @NotNull
   private final BinaryMessenger messenger;

   public SoraEditorFactory(@NotNull BinaryMessenger messenger) {

super((MessageCodec)StandardMessageCodec.INSTANCE);
      Intrinsics.checkNotNullParameter(messenger, "messenger");

      this.messenger = messenger;
   }

   @NotNull
   public PlatformView create(@NotNull Context context, int viewId, @Nullable Object args) {
      Intrinsics.checkNotNullParameter(context, "context");
      return new SoraEditorPlatformView(context, viewId, this.messenger, args instanceof Map ? (Map)args : null);
   }
}
