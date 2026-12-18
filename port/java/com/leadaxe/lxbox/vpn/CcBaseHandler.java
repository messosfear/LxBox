package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.util.Log;
import io.nekohasekai.libbox.CommandClientHandler;
import io.nekohasekai.libbox.ConnectionEvents;
import io.nekohasekai.libbox.DnsQuery;
import io.nekohasekai.libbox.LogIterator;
import io.nekohasekai.libbox.OutboundGroupItemIterator;
import io.nekohasekai.libbox.OutboundGroupIterator;
import io.nekohasekai.libbox.StatusMessage;
import io.nekohasekai.libbox.StringIterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nCommandClientShared.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommandClientShared.kt\ncom/leadaxe/lxbox/vpn/CcBaseHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,427:1\n1#2:428\n*E\n"})
public abstract class CcBaseHandler implements CommandClientHandler {
   private final int gen;

   public CcBaseHandler(int gen) {
      this.gen = gen;
   }

   protected final int getGen() {
      return this.gen;
   }

   public void connected() {
      CcBaseHandler var1 = this;

      try {
         CcBaseHandler $this$connected_u24lambda_u240_1 = var1;
         int $i$a$_runCatching_CcBaseHandler$connected$1_1_102_0 = 0;
         $this$connected_u24lambda_u240_1 = (CcBaseHandler)KotlinResult.ok(
            Log.d("BoxCommandClient", "connected gen=" + $this$connected_u24lambda_u240_1.gen)
         );
      } catch (Throwable var4) {
         Object var2 = KotlinResult.ok(ResultKt.createFailure(var4));
      }
   }

   public void disconnected(@NotNull String message) {
      Intrinsics.checkNotNullParameter(message, "message");
      CcBaseHandler var2 = this;

      try {
         CcBaseHandler $this$disconnected_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_CcBaseHandler$disconnected$1_1_104_0 = 0;
         $this$disconnected_u24lambda_u240_1 = (CcBaseHandler)KotlinResult.ok(
            Log.d("BoxCommandClient", "disconnected gen=" + $this$disconnected_u24lambda_u240_1.gen + ": " + message)
         );
      } catch (Throwable var5) {
         Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
      }
   }

   public void clearLogs() {
      CcBaseHandler var1 = this;

      try {
         CcBaseHandler $this$clearLogs_u24lambda_u240_1 = var1;
         int $i$a$_runCatching_CcBaseHandler$clearLogs$1_1_106_0 = 0;
         $this$clearLogs_u24lambda_u240_1 = (CcBaseHandler)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var4) {
         Object var2 = KotlinResult.ok(ResultKt.createFailure(var4));
      }
   }

   public void setDefaultLogLevel(int level) {
      CcBaseHandler var2 = this;

      try {
         CcBaseHandler $this$setDefaultLogLevel_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_CcBaseHandler$setDefaultLogLevel$1_1_107_0 = 0;
         $this$setDefaultLogLevel_u24lambda_u240_1 = (CcBaseHandler)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var5) {
         Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
      }
   }

   public void initializeClashMode(@Nullable StringIterator modeList, @Nullable String currentMode) {
      CcBaseHandler var3 = this;

      try {
         CcBaseHandler $this$initializeClashMode_u24lambda_u240_1 = var3;
         int $i$a$_runCatching_CcBaseHandler$initializeClashMode$1_1_108_0 = 0;
         $this$initializeClashMode_u24lambda_u240_1 = (CcBaseHandler)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var6) {
         Object var4 = KotlinResult.ok(ResultKt.createFailure(var6));
      }
   }

   public void updateClashMode(@Nullable String newMode) {
      CcBaseHandler var2 = this;

      try {
         CcBaseHandler $this$updateClashMode_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_CcBaseHandler$updateClashMode$1_1_109_0 = 0;
         $this$updateClashMode_u24lambda_u240_1 = (CcBaseHandler)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var5) {
         Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
      }
   }

   public void writeLogs(@Nullable LogIterator messageList) {
      CcBaseHandler var2 = this;

      try {
         CcBaseHandler $this$writeLogs_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_CcBaseHandler$writeLogs$1_1_110_0 = 0;
         $this$writeLogs_u24lambda_u240_1 = (CcBaseHandler)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var5) {
         Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
      }
   }

   public void writeStatus(@Nullable StatusMessage message) {
      CcBaseHandler var2 = this;

      try {
         CcBaseHandler $this$writeStatus_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_CcBaseHandler$writeStatus$1_1_111_0 = 0;
         $this$writeStatus_u24lambda_u240_1 = (CcBaseHandler)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var5) {
         Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
      }
   }

   public void writeGroups(@Nullable OutboundGroupIterator groups) {
      CcBaseHandler var2 = this;

      try {
         CcBaseHandler $this$writeGroups_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_CcBaseHandler$writeGroups$1_1_112_0 = 0;
         $this$writeGroups_u24lambda_u240_1 = (CcBaseHandler)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var5) {
         Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
      }
   }

   public void writeOutbounds(@Nullable OutboundGroupItemIterator outbounds) {
      CcBaseHandler var2 = this;

      try {
         CcBaseHandler $this$writeOutbounds_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_CcBaseHandler$writeOutbounds$1_1_113_0 = 0;
         $this$writeOutbounds_u24lambda_u240_1 = (CcBaseHandler)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var5) {
         Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
      }
   }

   public void writeConnectionEvents(@Nullable ConnectionEvents message) {
      CcBaseHandler var2 = this;

      try {
         CcBaseHandler $this$writeConnectionEvents_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_CcBaseHandler$writeConnectionEvents$1_1_114_0 = 0;
         $this$writeConnectionEvents_u24lambda_u240_1 = (CcBaseHandler)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var5) {
         Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
      }
   }

   public void writeDNSQuery(@Nullable DnsQuery query) {
      CcBaseHandler var2 = this;

      try {
         CcBaseHandler $this$writeDNSQuery_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_CcBaseHandler$writeDNSQuery$1_1_117_0 = 0;
         $this$writeDNSQuery_u24lambda_u240_1 = (CcBaseHandler)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var5) {
         Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
      }
   }
}
