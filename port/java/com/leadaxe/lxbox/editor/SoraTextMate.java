package com.leadaxe.lxbox.editor;

import android.content.Context;
import io.github.rosemoe.sora.langs.textmate.registry.FileProviderRegistry;
import io.github.rosemoe.sora.langs.textmate.registry.GrammarRegistry;
import io.github.rosemoe.sora.langs.textmate.registry.ThemeRegistry;
import io.github.rosemoe.sora.langs.textmate.registry.dsl.GrammarDefinitionDSLKt;
import io.github.rosemoe.sora.langs.textmate.registry.dsl.LanguageDefinitionBuilder;
import io.github.rosemoe.sora.langs.textmate.registry.dsl.LanguageDefinitionListBuilder;
import io.github.rosemoe.sora.langs.textmate.registry.model.ThemeModel;
import io.github.rosemoe.sora.langs.textmate.registry.provider.AssetsFileResolver;
import io.github.rosemoe.sora.langs.textmate.registry.provider.FileResolver;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.eclipse.tm4e.core.registry.IThemeSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class SoraTextMate {
   @NotNull
   public static final SoraTextMate INSTANCE = new SoraTextMate();
   private static volatile boolean ready;

   private SoraTextMate() {
   }

   public final void ensure(@NotNull Context context) {
      Intrinsics.checkNotNullParameter(context, "context");
      if (!ready) {
         synchronized (this) {
            int $i$a$_synchronized_SoraTextMate$ensure$1_1_96_0 = 0;
            if (!ready) {
               FileProviderRegistry files_1 = FileProviderRegistry.getInstance();
               files_1.addFileProvider((FileResolver)(new AssetsFileResolver(context.getApplicationContext().getAssets())));
               ThemeRegistry themes_1 = ThemeRegistry.getInstance();
               String[] var6 = new String[]{"lx-light", "lx-dark"};

               for (String name_1 : CollectionsKt.listOf(var6)) {
                  String path_1 = "sora/" + name_1 + ".json";
                  ThemeModel model_1 = new ThemeModel(IThemeSource.fromInputStream(files_1.tryGetInputStream(path_1), path_1, null), name_1);
                  model_1.setDark(Intrinsics.areEqual(name_1, "lx-dark"));
                  themes_1.loadTheme(model_1, false);
               }

               GrammarRegistry.getInstance().loadGrammars(GrammarDefinitionDSLKt.languages((p0) -> SoraTextMate.ensure$lambda$0$0(p0)));
               ready = true;
               Unit var12 = Unit.INSTANCE;
               return;
            }
         }
      }
   }

   public final void setDark(boolean dark) {
      String name = dark ? "lx-dark" : "lx-light";
      ThemeRegistry themes = ThemeRegistry.getInstance();
      ThemeModel var10000 = themes.getCurrentThemeModel();
      if (!Intrinsics.areEqual(var10000 != null ? var10000.getName() : null, name)) {
         themes.setTheme(name);
      }
   }

   @Nullable
   public final String scopeOf(@Nullable String language) {
      if (language != null) {
         switch (language.hashCode()) {
            case 104420:
               if (language.equals("ini")) {
                  return "source.ini";
               }
               break;
            case 116076:
               if (language.equals("uri")) {
                  return "source.lxuri";
               }
               break;
            case 3271912:
               if (language.equals("json")) {
                  return "source.json";
               }
         }
      }

      return null;
   }

   private static final Unit ensure$lambda$0$0$0(LanguageDefinitionBuilder $this$language) {
      Intrinsics.checkNotNullParameter($this$language, "$this$language");
      $this$language.setGrammar("sora/json.tmLanguage.json");
      $this$language.setScopeName("source.json");
      $this$language.setLanguageConfiguration("sora/json.language-configuration.json");
      return Unit.INSTANCE;
   }

   private static final Unit ensure$lambda$0$0$1(LanguageDefinitionBuilder $this$language) {
      Intrinsics.checkNotNullParameter($this$language, "$this$language");
      $this$language.setGrammar("sora/ini.tmLanguage.json");
      $this$language.setScopeName("source.ini");
      return Unit.INSTANCE;
   }

   private static final Unit ensure$lambda$0$0$2(LanguageDefinitionBuilder $this$language) {
      Intrinsics.checkNotNullParameter($this$language, "$this$language");
      $this$language.setGrammar("sora/uri.tmLanguage.json");
      $this$language.setScopeName("source.lxuri");
      return Unit.INSTANCE;
   }

   private static final Unit ensure$lambda$0$0(LanguageDefinitionListBuilder $this$languages) {
      Intrinsics.checkNotNullParameter($this$languages, "$this$languages");
      $this$languages.language("json", (p0) -> SoraTextMate.ensure$lambda$0$0$0(p0));
      $this$languages.language("ini", (p0) -> SoraTextMate.ensure$lambda$0$0$1(p0));
      $this$languages.language("lxuri", (p0) -> SoraTextMate.ensure$lambda$0$0$2(p0));
      return Unit.INSTANCE;
   }
}
