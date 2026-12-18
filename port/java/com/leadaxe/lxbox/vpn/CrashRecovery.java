package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.util.Log;
import java.io.File;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nCrashRecovery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrashRecovery.kt\ncom/leadaxe/lxbox/vpn/CrashRecovery\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1#2:125\n*E\n"})
public final class CrashRecovery {
   @NotNull
   public static final CrashRecovery INSTANCE = new CrashRecovery();
   @NotNull
   private static final String TAG = "CrashRecovery";
   @NotNull
   private static final String CRASH_REPORT_NAME = "CrashReport-lxbox.log";

   private CrashRecovery() {
   }

   public final boolean crashedOnPreviousLaunch(@NotNull File workingDir) {
      Intrinsics.checkNotNullParameter(workingDir, "workingDir");
      File report = new File(workingDir, "CrashReport-lxbox.log");
      CrashRecovery var3 = this;

      Object $this$crashedOnPreviousLaunch_u24lambda_u240_1;
      try {
         $this$crashedOnPreviousLaunch_u24lambda_u240_1 = var3;
         int $i$a$_runCatching_CrashRecovery$crashedOnPreviousLaunch$1_1_67_0 = 0;
         $this$crashedOnPreviousLaunch_u24lambda_u240_1 = (CrashRecovery)KotlinResult.ok(report.isFile() && report.length() > 0L);
      } catch (Throwable var6) {
         $this$crashedOnPreviousLaunch_u24lambda_u240_1 = (CrashRecovery)KotlinResult.ok(ResultKt.createFailure(var6));
      }

      Throwable var10000 = KotlinResult.exceptionOrNull($this$crashedOnPreviousLaunch_u24lambda_u240_1);
      if (var10000 == null) {
         var10000 = (Throwable)$this$crashedOnPreviousLaunch_u24lambda_u240_1;
      } else {
         $this$crashedOnPreviousLaunch_u24lambda_u240_1 = var10000;
         int $i$a$_getOrElse_CrashRecovery$crashedOnPreviousLaunch$2_2_68_0 = 0;
         Log.w("CrashRecovery", "crash report probe failed: " + ((Throwable)$this$crashedOnPreviousLaunch_u24lambda_u240_1).getMessage());
         var10000 = false;
      }

      return (Boolean)var10000;
   }

   public final void resetKernelCaches(@NotNull File tempDir) {
      Intrinsics.checkNotNullParameter(tempDir, "tempDir");
      Log.i("CrashRecovery", "[§334] previous launch crashed — resetting kernel caches");
      BoxVpnService.Companion.deleteCacheDbFile$app_debug();
      this.clearTempDir(tempDir);
   }

   private final void clearTempDir(File tempDir) {
      Pair r = this.deleteContents$app_debug(tempDir);
      if (r == null) {
         Log.i("CrashRecovery", "[§334] temp dir unreadable or absent — nothing to clear");
      } else {
         Log.i("CrashRecovery", "[§334] temp dir cleared: " + r.getFirst() + "/" + r.getSecond() + " (" + tempDir.getAbsolutePath() + ")");
      }
   }

   @Nullable
   public final Pair<Integer, Integer> deleteContents$app_debug(@NotNull File dir) {
      Intrinsics.checkNotNullParameter(dir, "dir");
      CrashRecovery var4 = this;

      Object $this$deleteContents_u24lambda_u240_1;
      try {
         $this$deleteContents_u24lambda_u240_1 = var4;
         int $i$a$_runCatching_CrashRecovery$deleteContents$entries$1_1_116_0 = 0;
         $this$deleteContents_u24lambda_u240_1 = (CrashRecovery)KotlinResult.ok(dir.listFiles());
      } catch (Throwable var11) {
         $this$deleteContents_u24lambda_u240_1 = (CrashRecovery)KotlinResult.ok(ResultKt.createFailure(var11));
      }

      File[] var10000 = (File[])(KotlinResult.isFailure($this$deleteContents_u24lambda_u240_1) ? null : $this$deleteContents_u24lambda_u240_1);
      if (var10000 == null) {
         return null;
      } else {
         File[] entries = var10000;
         int removed = 0;
         int var12 = 0;

         for (int var14 = entries.length; var12 < var14; var12++) {
            File entry = entries[var12];
            CrashRecovery var7 = this;

            Object $this$deleteContents_u24lambda_u241_2;
            try {
               $this$deleteContents_u24lambda_u241_2 = var7;
               int $i$a$_runCatching_CrashRecovery$deleteContents$1_2_119_0 = 0;
               Intrinsics.checkNotNull(entry);
               $this$deleteContents_u24lambda_u241_2 = (CrashRecovery)KotlinResult.ok(FilesKt.deleteRecursively(entry));
            } catch (Throwable var10) {
               $this$deleteContents_u24lambda_u241_2 = (CrashRecovery)KotlinResult.ok(ResultKt.createFailure(var10));
            }

            $this$deleteContents_u24lambda_u241_2 = false;
            if ((Boolean)(
               KotlinResult.isFailure($this$deleteContents_u24lambda_u241_2) ? $this$deleteContents_u24lambda_u241_2 : $this$deleteContents_u24lambda_u241_2
            )) {
               removed++;
            }
         }

         return TuplesKt.to(removed, entries.length);
      }
   }
}
