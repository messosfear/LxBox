package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.util.Log;
import androidx.core.content.pm.PackageInfoCompat;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@SourceDebugExtension({"SMAP\nConfigFile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigFile.kt\ncom/leadaxe/lxbox/vpn/ConfigFile\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n1#2:122\n*E\n"})
public final class ConfigFile {
   @NotNull
   public static final ConfigFile INSTANCE = new ConfigFile();
   @NotNull
   private static final String TAG = "ConfigManager";
   @NotNull
   private static final String CONFIG_FILE = "singbox_config.json";
   @NotNull
   private static final String VERSION_FILE = "singbox_config.version";
   @NotNull
   private static final String START_AFTER_REBUILD_FILE = "start_after_rebuild";
   @NotNull
   private static final Object writeLock = new Object();

   private ConfigFile() {
   }

   private final File file(Context ctx) {
      return new File(ctx.getFilesDir(), "singbox_config.json");
   }

   // $VF: Extended synchronized range to monitorexit
   @Nullable
   public final String write(@NotNull Context ctx, @NotNull String json) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(json, "json");

      String clean;
      try {
         clean = this.stripClashApi(json);
         Object var5 = writeLock;
         synchronized (var5) {
            int $i$a$_synchronized_ConfigFile$write$1_1_28_0 = 0;
            File target_1 = INSTANCE.file(ctx);
            File tmp_1 = new File(target_1.getParentFile(), "singbox_config.json.tmp");
            FilesKt.writeText(tmp_1, clean, null);
            if (!tmp_1.renameTo(target_1)) {
               FilesKt.writeText(target_1, clean, null);
               tmp_1.delete();
            }

            ConfigFile var9 = INSTANCE;

            Object var10;
            try {
               int $i$a$_runCatching_ConfigFile$write$1$1_2_40_1 = 0;
               FilesKt.writeText(var9.versionFile(ctx), String.valueOf(var9.appVersionCode(ctx)), null);
               var10 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var13) {
               var10 = KotlinResult.ok(ResultKt.createFailure(var13));
            }

            Throwable var10000 = KotlinResult.exceptionOrNull(var10);
            if (var10000 != null) {
               var10 = var10000;
               int $i$a$_onFailure_ConfigFile$write$1$2_3_41_1 = 0;
               Log.w("ConfigManager", "Failed to write config version: " + ((Throwable)var10).getMessage());
            }
         }

         Log.d("ConfigManager", "Config saved (" + clean.length() + " bytes)");
         clean = clean;
      } catch (Exception var15) {
         Log.e("ConfigManager", "Failed to save config", var15);
         clean = null;
      }

      return clean;
   }

   @Nullable
   public final String read(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");

      String f;
      try {
         File fx = this.file(ctx);
         f = fx.exists() ? this.stripClashApi(FilesKt.readText(fx, null)) : null;
      } catch (Exception var4) {
         Log.e("ConfigManager", "Failed to load config", var4);
         f = null;
      }

      return f;
   }

   public final boolean isFromOtherVersion(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");

      boolean stamp;
      try {
         if (!this.file(ctx).exists()) {
            return false;
         }

         File stampx = this.versionFile(ctx);
         if (!stampx.exists()) {
            return true;
         }

         stamp = !Intrinsics.areEqual(StringsKt.trim(FilesKt.readText(stampx, null)).toString(), String.valueOf(this.appVersionCode(ctx)));
      } catch (Exception var4) {
         Log.w("ConfigManager", "isFromOtherVersion failed: " + var4.getMessage());
         stamp = false;
      }

      return stamp;
   }

   public final void markStartAfterRebuild(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      ConfigFile var2 = this;

      Object $this$markStartAfterRebuild_u24lambda_u240_1;
      try {
         $this$markStartAfterRebuild_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_ConfigFile$markStartAfterRebuild$1_1_81_0 = 0;
         FilesKt.writeText(new File(ctx.getFilesDir(), "start_after_rebuild"), "1", null);
         $this$markStartAfterRebuild_u24lambda_u240_1 = (ConfigFile)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var6) {
         $this$markStartAfterRebuild_u24lambda_u240_1 = (ConfigFile)KotlinResult.ok(ResultKt.createFailure(var6));
      }

      Throwable var10000 = KotlinResult.exceptionOrNull($this$markStartAfterRebuild_u24lambda_u240_1);
      if (var10000 != null) {
         $this$markStartAfterRebuild_u24lambda_u240_1 = var10000;
         int $i$a$_onFailure_ConfigFile$markStartAfterRebuild$2_3_82_0 = 0;
         Log.w("ConfigManager", "markStartAfterRebuild failed: " + ((Throwable)$this$markStartAfterRebuild_u24lambda_u240_1).getMessage());
      }
   }

   public final boolean takeStartAfterRebuild(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      ConfigFile var2 = this;

      Object $this$takeStartAfterRebuild_u24lambda_u240_1;
      try {
         $this$takeStartAfterRebuild_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_ConfigFile$takeStartAfterRebuild$1_1_88_0 = 0;
         File f_1 = new File(ctx.getFilesDir(), "start_after_rebuild");
         $this$takeStartAfterRebuild_u24lambda_u240_1 = (ConfigFile)KotlinResult.ok(f_1.exists() && f_1.delete());
      } catch (Throwable var6) {
         $this$takeStartAfterRebuild_u24lambda_u240_1 = (ConfigFile)KotlinResult.ok(ResultKt.createFailure(var6));
      }

      Boolean var9 = false;
      return (Boolean)(KotlinResult.isFailure($this$takeStartAfterRebuild_u24lambda_u240_1) ? var9 : $this$takeStartAfterRebuild_u24lambda_u240_1);
   }

   private final File versionFile(Context ctx) {
      return new File(ctx.getFilesDir(), "singbox_config.version");
   }

   private final long appVersionCode(Context ctx) {
      PackageInfo info = ctx.getPackageManager().getPackageInfo(ctx.getPackageName(), 0);
      return PackageInfoCompat.getLongVersionCode(info);
   }

   private final String stripClashApi(String json) {
      String var2;
      try {
         JSONObject root = new JSONObject(json);
         JSONObject var10000 = root.optJSONObject("experimental");
         if (var10000 == null) {
            return json;
         }

         JSONObject exp = var10000;
         if (!exp.has("clash_api")) {
            return json;
         }

         exp.remove("clash_api");
         Log.d("ConfigManager", "stripClashApi: removed experimental.clash_api (rc.2 has no with_clash_api)");
         var2 = root.toString();
         Intrinsics.checkNotNull(var2);
         var2 = var2;
      } catch (Exception var5) {
         Log.w("ConfigManager", "stripClashApi failed, passing through: " + var5.getMessage());
         var2 = json;
      }

      return var2;
   }
}
