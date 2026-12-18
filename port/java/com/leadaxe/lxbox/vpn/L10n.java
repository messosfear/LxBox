package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import android.os.Build.VERSION;
import android.util.Log;
import androidx.annotation.RequiresApi;
import io.nekohasekai.libbox.Libbox;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nL10n.kt\nKotlin\n*S Kotlin\n*F\n+ 1 L10n.kt\ncom/leadaxe/lxbox/vpn/L10n\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,160:1\n1#2:161\n*E\n"})
public final class L10n {
   @NotNull
   public static final L10n INSTANCE = new L10n();
   @NotNull
   private static final String TAG = "L10n";
   @NotNull
   private static final Set<String> KNOWN;
   @NotNull
   public static final String SETTING_SYSTEM = "system";

   private L10n() {
   }

   @NotNull
   public final String setting(@NotNull Context base) {
      Intrinsics.checkNotNullParameter(base, "base");
      String v = BootReceiver.Companion.getAppLanguage(base);
      return KNOWN.contains(v) ? v : "system";
   }

   @NotNull
   public final Context ctx(@NotNull Context base) {
      Intrinsics.checkNotNullParameter(base, "base");
      String s = this.setting(base);
      if (Intrinsics.areEqual(s, "system")) {
         return base;
      } else {
         Configuration cfg = new Configuration(base.getResources().getConfiguration());
         cfg.setLocale(new Locale(s));
         Context var10000 = base.createConfigurationContext(cfg);
         Intrinsics.checkNotNullExpressionValue(var10000, "createConfigurationContext(...)");
         return var10000;
      }
   }

   @NotNull
   public final String str(@NotNull Context base, int id, @NotNull Object... args) {
      Intrinsics.checkNotNullParameter(base, "base");
      Intrinsics.checkNotNullParameter(args, "args");
      String var10000;
      if (args.length == 0) {
         var10000 = this.ctx(base).getString(id);
         Intrinsics.checkNotNullExpressionValue(var10000, "getString(...)");
      } else {
         var10000 = this.ctx(base).getString(id, Arrays.copyOf(args, args.length));
         Intrinsics.checkNotNullExpressionValue(var10000, "getString(...)");
      }

      return var10000;
   }

   @NotNull
   public final String plural(@NotNull Context base, int id, int count, @NotNull Object... args) {
      Intrinsics.checkNotNullParameter(base, "base");
      Intrinsics.checkNotNullParameter(args, "args");
      String var10000 = this.ctx(base).getResources().getQuantityString(id, count, Arrays.copyOf(args, args.length));
      Intrinsics.checkNotNullExpressionValue(var10000, "getQuantityString(...)");
      return var10000;
   }

   public final void applySetting(@NotNull Context base, @NotNull String raw) {
      Intrinsics.checkNotNullParameter(base, "base");
      Intrinsics.checkNotNullParameter(raw, "raw");
      String s = KNOWN.contains(raw) ? raw : "system";
      BootReceiver.Companion.setAppLanguage(base, s);
      if (VERSION.SDK_INT >= 33) {
         L10n var4 = this;

         Object $this$applySetting_u24lambda_u240_1;
         try {
            $this$applySetting_u24lambda_u240_1 = var4;
            int $i$a$_runCatching_L10n$applySetting$1_1_66_0 = 0;
            $this$applySetting_u24lambda_u240_1.pushApplicationLocales(base, s);
            $this$applySetting_u24lambda_u240_1 = (L10n)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var8) {
            $this$applySetting_u24lambda_u240_1 = (L10n)KotlinResult.ok(ResultKt.createFailure(var8));
         }

         Throwable var10000 = KotlinResult.exceptionOrNull($this$applySetting_u24lambda_u240_1);
         if (var10000 != null) {
            Throwable var10 = var10000;
            int $i$a$_onFailure_L10n$applySetting$2_3_67_0 = 0;
            Log.w("L10n", "LocaleManager push failed: " + var10.getMessage());
         }
      }

      this.refreshSurfaces(base);
   }

   @RequiresApi(33)
   private final void pushApplicationLocales(Context base, String s) {
      LocaleManager var10000 = (LocaleManager)base.getSystemService(LocaleManager.class);
      if (var10000 != null) {
         LocaleManager lm = var10000;
         lm.setApplicationLocales(Intrinsics.areEqual(s, "system") ? LocaleList.getEmptyLocaleList() : LocaleList.forLanguageTags(s));
         BootReceiver.Companion.setLastPushedLocale(base, Intrinsics.areEqual(s, "system") ? "" : s);
      }
   }

   public final void refreshSurfaces(@NotNull Context base) {
      Intrinsics.checkNotNullParameter(base, "base");
      L10n var2 = this;

      Object $this$refreshSurfaces_u24lambda_u240_1;
      try {
         $this$refreshSurfaces_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_L10n$refreshSurfaces$1_1_90_0 = 0;
         ServiceNotification.Companion.createChannel(base);
         $this$refreshSurfaces_u24lambda_u240_1 = (L10n)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var9) {
         $this$refreshSurfaces_u24lambda_u240_1 = (L10n)KotlinResult.ok(ResultKt.createFailure(var9));
      }

      Throwable var10000 = KotlinResult.exceptionOrNull($this$refreshSurfaces_u24lambda_u240_1);
      if (var10000 != null) {
         $this$refreshSurfaces_u24lambda_u240_1 = var10000;
         int $i$a$_onFailure_L10n$refreshSurfaces$2_3_91_0 = 0;
         Log.w("L10n", "channel resubmit failed: " + ((Throwable)$this$refreshSurfaces_u24lambda_u240_1).getMessage());
      }

      var2 = this;

      try {
         $this$refreshSurfaces_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_L10n$refreshSurfaces$3_4_95_0 = 0;
         BoxVpnService.Companion.updateNotification(base);
         $this$refreshSurfaces_u24lambda_u240_1 = (L10n)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var8) {
         $this$refreshSurfaces_u24lambda_u240_1 = (L10n)KotlinResult.ok(ResultKt.createFailure(var8));
      }

      var10000 = KotlinResult.exceptionOrNull($this$refreshSurfaces_u24lambda_u240_1);
      if (var10000 != null) {
         $this$refreshSurfaces_u24lambda_u240_1 = var10000;
         int $i$a$_onFailure_L10n$refreshSurfaces$4_6_96_0 = 0;
         Log.w("L10n", "notification relabel failed: " + ((Throwable)$this$refreshSurfaces_u24lambda_u240_1).getMessage());
      }

      var2 = this;

      try {
         $this$refreshSurfaces_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_L10n$refreshSurfaces$5_7_98_0 = 0;
         QuickShortcuts.INSTANCE.relabel(base);
         $this$refreshSurfaces_u24lambda_u240_1 = (L10n)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var7) {
         $this$refreshSurfaces_u24lambda_u240_1 = (L10n)KotlinResult.ok(ResultKt.createFailure(var7));
      }

      var10000 = KotlinResult.exceptionOrNull($this$refreshSurfaces_u24lambda_u240_1);
      if (var10000 != null) {
         $this$refreshSurfaces_u24lambda_u240_1 = var10000;
         int $i$a$_onFailure_L10n$refreshSurfaces$6_9_99_0 = 0;
         Log.w("L10n", "shortcuts relabel failed: " + ((Throwable)$this$refreshSurfaces_u24lambda_u240_1).getMessage());
      }

      var2 = this;

      try {
         $this$refreshSurfaces_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_L10n$refreshSurfaces$7_10_101_0 = 0;
         LxBoxTileService.Companion.refreshTile(base);
         $this$refreshSurfaces_u24lambda_u240_1 = (L10n)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var6) {
         $this$refreshSurfaces_u24lambda_u240_1 = (L10n)KotlinResult.ok(ResultKt.createFailure(var6));
      }

      var10000 = KotlinResult.exceptionOrNull($this$refreshSurfaces_u24lambda_u240_1);
      if (var10000 != null) {
         $this$refreshSurfaces_u24lambda_u240_1 = var10000;
         int $i$a$_onFailure_L10n$refreshSurfaces$8_12_102_0 = 0;
         Log.w("L10n", "tile refresh failed: " + ((Throwable)$this$refreshSurfaces_u24lambda_u240_1).getMessage());
      }

      this.applyLibboxLocale(base);
   }

   public final void applyLibboxLocale(@NotNull Context base) {
      Intrinsics.checkNotNullParameter(base, "base");
      if (BoxApplication.Companion.getLibboxLoaded()) {
         this.setLibboxLocale(this.setting(base));
      }
   }

   public final void setLibboxLocale(@NotNull String raw) {
      Intrinsics.checkNotNullParameter(raw, "raw");
      String s = KNOWN.contains(raw) ? raw : "system";
      L10n var3 = this;

      Object $this$setLibboxLocale_u24lambda_u240_1;
      try {
         $this$setLibboxLocale_u24lambda_u240_1 = var3;
         int $i$a$_runCatching_L10n$setLibboxLocale$1_1_125_0 = 0;
         if (Intrinsics.areEqual(s, "system")) {
            Object var7;
            try {
               int $i$a$_runCatching_L10n$setLibboxLocale$1$1_2_129_1 = 0;
               String var10000 = Locale.getDefault().toLanguageTag();
               Intrinsics.checkNotNullExpressionValue(var10000, "toLanguageTag(...)");
               Libbox.setLocale(StringsKt.replace(var10000, "-", "_", false));
               var7 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var12) {
               var7 = KotlinResult.ok(ResultKt.createFailure(var12));
            }

            var7 = KotlinResult.exceptionOrNull(var7);
            Object var19;
            if (var7 == null) {
               var19 = var7;
            } else {
               Object var9;
               try {
                  int $i$a$_recoverCatching_L10n$setLibboxLocale$1$2_3_132_1 = 0;
                  Libbox.setLocale(Locale.getDefault().getLanguage());
                  var9 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var11) {
                  var9 = KotlinResult.ok(ResultKt.createFailure(var11));
               }

               var19 = var9;
            }

            Object var16 = var19;
            ResultKt.throwOnFailure(var16);
         } else {
            Libbox.setLocale(s);
         }

         $this$setLibboxLocale_u24lambda_u240_1 = (L10n)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var13) {
         $this$setLibboxLocale_u24lambda_u240_1 = (L10n)KotlinResult.ok(ResultKt.createFailure(var13));
      }

      Throwable var20 = KotlinResult.exceptionOrNull($this$setLibboxLocale_u24lambda_u240_1);
      if (var20 != null) {
         $this$setLibboxLocale_u24lambda_u240_1 = var20;
         int $i$a$_onFailure_L10n$setLibboxLocale$2_5_138_0 = 0;
         Log.w("L10n", "Libbox.setLocale failed: " + ((Throwable)$this$setLibboxLocale_u24lambda_u240_1).getMessage());
      }
   }

   @NotNull
   public final Map<String, Object> appLanguageState(@NotNull Context base) {
      Intrinsics.checkNotNullParameter(base, "base");
      if (VERSION.SDK_INT < 33) {
         return MapsKt.mapOf(TuplesKt.to("supported", false));
      } else {
         L10n var2 = this;

         Object $this$appLanguageState_u24lambda_u240_1;
         try {
            $this$appLanguageState_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_L10n$appLanguageState$1_1_145_0 = 0;
            $this$appLanguageState_u24lambda_u240_1 = (L10n)KotlinResult.ok($this$appLanguageState_u24lambda_u240_1.readAppLanguageState(base));
         } catch (Throwable var5) {
            $this$appLanguageState_u24lambda_u240_1 = (L10n)KotlinResult.ok(ResultKt.createFailure(var5));
         }

         Object var10000;
         if (KotlinResult.exceptionOrNull($this$appLanguageState_u24lambda_u240_1) == null) {
            var10000 = $this$appLanguageState_u24lambda_u240_1;
         } else {
            int $i$a$_getOrElse_L10n$appLanguageState$2_2_146_0 = 0;
            var10000 = MapsKt.mapOf(TuplesKt.to("supported", false));
         }

         return (Map<String, Object>)var10000;
      }
   }

   @RequiresApi(33)
   private final Map<String, Object> readAppLanguageState(Context base) {
      LocaleManager var10000 = (LocaleManager)base.getSystemService(LocaleManager.class);
      if (var10000 == null) {
         return MapsKt.mapOf(TuplesKt.to("supported", false));
      } else {
         LocaleManager lm = var10000;
         Pair[] var3 = new Pair[]{
            TuplesKt.to("supported", true),
            TuplesKt.to("applicationLocales", lm.getApplicationLocales().toLanguageTags()),
            TuplesKt.to("lastPushedLocale", BootReceiver.Companion.getLastPushedLocale(base))
         };
         return MapsKt.mapOf(var3);
      }
   }

   static {
      String[] var0 = new String[]{"system", "en", "ru", "zh"};
      KNOWN = SetsKt.setOf(var0);
   }
}
