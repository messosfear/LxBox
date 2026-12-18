package com.leadaxe.lxbox.vpn;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nConfigManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigManager.kt\ncom/leadaxe/lxbox/vpn/ConfigManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class ConfigManager {
   @NotNull
   public static final ConfigManager INSTANCE = new ConfigManager();
   @NotNull
   private static volatile String notificationTitle = "L×Box";
   @NotNull
   private static volatile String notificationText = "";
   @Nullable
   private static volatile String cachedConfig;

   private ConfigManager() {
   }

   @NotNull
   public final String getNotificationTitle() {
      return notificationTitle;
   }

   @NotNull
   public final String getNotificationText() {
      return notificationText;
   }

   @NotNull
   public final String load() {
      if (cachedConfig != null) {
         String it_1 = cachedConfig;
         int $i$a$_let_ConfigManager$load$1_1_26_0 = 0;
         return it_1;
      } else {
         String var10000 = ConfigFile.INSTANCE.read(BoxApplication.Companion.getApplication());
         if (var10000 == null) {
            return "{}";
         } else {
            String content = var10000;
            cachedConfig = content;
            return content;
         }
      }
   }

   public final void invalidate() {
      cachedConfig = null;
   }

   public final void setNotificationTitle(@NotNull String title) {
      Intrinsics.checkNotNullParameter(title, "title");
      notificationTitle = title;
   }

   public final void setNotificationText(@NotNull String text) {
      Intrinsics.checkNotNullParameter(text, "text");
      notificationText = text;
   }
}
