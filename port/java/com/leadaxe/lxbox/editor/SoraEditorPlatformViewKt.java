package com.leadaxe.lxbox.editor;

import android.content.Context;
import android.content.res.Configuration;
import android.view.ContextThemeWrapper;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

public final class SoraEditorPlatformViewKt {
   @NotNull
   public static final String SORA_EDITOR_VIEW_TYPE = "lxbox/sora_editor";
   @NotNull
   private static final String TAG = "SoraEditor";
   @NotNull
   private static final String THEME_LIGHT = "lx-light";
   @NotNull
   private static final String THEME_DARK = "lx-dark";
   private static final int SYNC_LIMIT = 262144;
   private static final long RELAYOUT_DELAY_MS = 500L;
   private static final long SYNC_DEBOUNCE_MS = 300L;

   private static final Context localized(Context context, String tag) {
      CharSequence config = tag;
      if (config == null || config.length() == 0) {
         return context;
      } else {
         Configuration configx = new Configuration(context.getResources().getConfiguration());
         configx.setLocale(Locale.forLanguageTag(tag));
         ContextThemeWrapper var3 = new ContextThemeWrapper(context, context.getTheme());
         int $i$a$_apply_SoraEditorPlatformViewKt$localized$1_1_151_0 = 0;
         var3.applyOverrideConfiguration(configx);
         return (Context)var3;
      }
   }

   // $VF: synthetic method
   public static final Context access$localized(Context context, String tag) {
      return localized(context, tag);
   }
}
