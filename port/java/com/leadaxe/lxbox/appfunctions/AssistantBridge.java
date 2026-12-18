package com.leadaxe.lxbox.appfunctions;

import com.leadaxe.lxbox.support.LxContinuationImpl;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import android.util.Log;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.app.NotificationCompat.Builder;
import com.leadaxe.lxbox.MainActivity;
import com.leadaxe.lxbox.R.string;
import com.leadaxe.lxbox.vpn.L10n;
import com.leadaxe.lxbox.vpn.UiCalls;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAssistantBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssistantBridge.kt\ncom/leadaxe/lxbox/appfunctions/AssistantBridge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n1#2:141\n*E\n"})
public final class AssistantBridge {
   @NotNull
   public static final AssistantBridge INSTANCE = new AssistantBridge();
   @NotNull
   private static final String TAG = "AssistantBridge";
   @NotNull
   private static final String METHOD = "assistantCall";
   @NotNull
   private static final String CHANNEL_ID = "lxbox_assistant";
   private static final int NOTIFICATION_ID = 7501;

   private AssistantBridge() {
   }

   @Nullable
   public final Object call(
      @NotNull Context param1,
      @NotNull String param2,
      @NotNull String param3,
      @Nullable String param4,
      @NotNull Continuation<? super AssistantLogic.ApiResult> param5
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 5
      // 002: instanceof com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1
      // 005: ifeq 029
      // 008: aload 5
      // 00a: checkcast com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1
      // 00d: astore 13
      // 00f: aload 13
      // 011: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.label I
      // 014: ldc -2147483648
      // 016: iand
      // 017: ifeq 029
      // 01a: aload 13
      // 01c: dup
      // 01d: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.label I
      // 020: ldc -2147483648
      // 022: isub
      // 023: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.label I
      // 026: goto 035
      // 029: new com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1
      // 02c: dup
      // 02d: aload 0
      // 02e: aload 5
      // 030: invokespecial com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.<init> (Lcom/leadaxe/lxbox/appfunctions/AssistantBridge;Lkotlin/coroutines/Continuation;)V
      // 033: astore 13
      // 035: aload 13
      // 037: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.result Ljava/lang/Object;
      // 03a: astore 12
      // 03c: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03f: astore 14
      // 041: aload 13
      // 043: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.label I
      // 046: tableswitch 552 0 2 26 130 407
      // 060: aload 12
      // 062: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 065: aload 1
      // 066: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 069: astore 6
      // 06b: getstatic com/leadaxe/lxbox/vpn/UiHold.INSTANCE Lcom/leadaxe/lxbox/vpn/UiHold;
      // 06e: aload 6
      // 070: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 073: aload 6
      // 075: invokevirtual com/leadaxe/lxbox/vpn/UiHold.callStarted (Landroid/content/Context;)V
      // 078: nop
      // 079: ldc2_w -1
      // 07c: lstore 7
      // 07e: nop
      // 07f: aload 0
      // 080: aload 2
      // 081: aload 3
      // 082: aload 4
      // 084: aload 13
      // 086: aload 13
      // 088: aload 1
      // 089: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 08c: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$0 Ljava/lang/Object;
      // 08f: aload 13
      // 091: aload 2
      // 092: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$1 Ljava/lang/Object;
      // 095: aload 13
      // 097: aload 3
      // 098: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$2 Ljava/lang/Object;
      // 09b: aload 13
      // 09d: aload 4
      // 09f: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$3 Ljava/lang/Object;
      // 0a2: aload 13
      // 0a4: aload 6
      // 0a6: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$4 Ljava/lang/Object;
      // 0a9: aload 13
      // 0ab: aconst_null
      // 0ac: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$5 Ljava/lang/Object;
      // 0af: aload 13
      // 0b1: lload 7
      // 0b3: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.J$0 J
      // 0b6: aload 13
      // 0b8: bipush 1
      // 0b9: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.label I
      // 0bc: invokespecial com/leadaxe/lxbox/appfunctions/AssistantBridge.invoke (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 0bf: dup
      // 0c0: aload 14
      // 0c2: if_acmpne 106
      // 0c5: aload 14
      // 0c7: areturn
      // 0c8: aload 13
      // 0ca: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.J$0 J
      // 0cd: lstore 7
      // 0cf: aload 13
      // 0d1: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$4 Ljava/lang/Object;
      // 0d4: checkcast android/content/Context
      // 0d7: astore 6
      // 0d9: aload 13
      // 0db: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$3 Ljava/lang/Object;
      // 0de: checkcast java/lang/String
      // 0e1: astore 4
      // 0e3: aload 13
      // 0e5: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$2 Ljava/lang/Object;
      // 0e8: checkcast java/lang/String
      // 0eb: astore 3
      // 0ec: aload 13
      // 0ee: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$1 Ljava/lang/Object;
      // 0f1: checkcast java/lang/String
      // 0f4: astore 2
      // 0f5: aload 13
      // 0f7: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$0 Ljava/lang/Object;
      // 0fa: checkcast android/content/Context
      // 0fd: astore 1
      // 0fe: nop
      // 0ff: aload 12
      // 101: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 104: aload 12
      // 106: checkcast com/leadaxe/lxbox/appfunctions/AssistantLogic$ApiResult
      // 109: astore 9
      // 10b: aload 9
      // 10d: ifnull 12f
      // 110: getstatic com/leadaxe/lxbox/appfunctions/AssistantLogic.INSTANCE Lcom/leadaxe/lxbox/appfunctions/AssistantLogic;
      // 113: aload 9
      // 115: invokevirtual com/leadaxe/lxbox/appfunctions/AssistantLogic.isNotReady (Lcom/leadaxe/lxbox/appfunctions/AssistantLogic$ApiResult;)Z
      // 118: ifne 12f
      // 11b: aload 9
      // 11d: astore 10
      // 11f: getstatic com/leadaxe/lxbox/vpn/UiHold.INSTANCE Lcom/leadaxe/lxbox/vpn/UiHold;
      // 122: aload 6
      // 124: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 127: aload 6
      // 129: invokevirtual com/leadaxe/lxbox/vpn/UiHold.callFinished (Landroid/content/Context;)V
      // 12c: aload 10
      // 12e: areturn
      // 12f: lload 7
      // 131: lconst_0
      // 132: lcmp
      // 133: ifge 13a
      // 136: lconst_0
      // 137: goto 140
      // 13a: invokestatic android/os/SystemClock.elapsedRealtime ()J
      // 13d: lload 7
      // 13f: lsub
      // 140: lstore 10
      // 142: getstatic com/leadaxe/lxbox/appfunctions/AssistantLogic.INSTANCE Lcom/leadaxe/lxbox/appfunctions/AssistantLogic;
      // 145: lload 7
      // 147: lconst_0
      // 148: lcmp
      // 149: iflt 150
      // 14c: bipush 1
      // 14d: goto 151
      // 150: bipush 0
      // 151: lload 10
      // 153: invokevirtual com/leadaxe/lxbox/appfunctions/AssistantLogic.bridgeStep (ZJ)Lcom/leadaxe/lxbox/appfunctions/AssistantLogic$BridgeStep;
      // 156: getstatic com/leadaxe/lxbox/appfunctions/AssistantBridge$WhenMappings.$EnumSwitchMapping$0 [I
      // 159: swap
      // 15a: invokevirtual com/leadaxe/lxbox/appfunctions/AssistantLogic$BridgeStep.ordinal ()I
      // 15d: iaload
      // 15e: tableswitch 246 1 3 26 45 210
      // 178: invokestatic android/os/SystemClock.elapsedRealtime ()J
      // 17b: lstore 7
      // 17d: aload 0
      // 17e: aload 6
      // 180: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 183: aload 6
      // 185: invokespecial com/leadaxe/lxbox/appfunctions/AssistantBridge.openApp (Landroid/content/Context;)V
      // 188: goto 07e
      // 18b: ldc2_w 200
      // 18e: aload 13
      // 190: aload 13
      // 192: aload 1
      // 193: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 196: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$0 Ljava/lang/Object;
      // 199: aload 13
      // 19b: aload 2
      // 19c: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$1 Ljava/lang/Object;
      // 19f: aload 13
      // 1a1: aload 3
      // 1a2: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$2 Ljava/lang/Object;
      // 1a5: aload 13
      // 1a7: aload 4
      // 1a9: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$3 Ljava/lang/Object;
      // 1ac: aload 13
      // 1ae: aload 6
      // 1b0: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$4 Ljava/lang/Object;
      // 1b3: aload 13
      // 1b5: aload 9
      // 1b7: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 1ba: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$5 Ljava/lang/Object;
      // 1bd: aload 13
      // 1bf: lload 7
      // 1c1: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.J$0 J
      // 1c4: aload 13
      // 1c6: lload 10
      // 1c8: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.J$1 J
      // 1cb: aload 13
      // 1cd: bipush 2
      // 1ce: putfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.label I
      // 1d1: invokestatic kotlinx/coroutines/DelayKt.delay (JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 1d4: dup
      // 1d5: aload 14
      // 1d7: if_acmpne 22c
      // 1da: aload 14
      // 1dc: areturn
      // 1dd: aload 13
      // 1df: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.J$1 J
      // 1e2: lstore 10
      // 1e4: aload 13
      // 1e6: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.J$0 J
      // 1e9: lstore 7
      // 1eb: aload 13
      // 1ed: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$5 Ljava/lang/Object;
      // 1f0: checkcast com/leadaxe/lxbox/appfunctions/AssistantLogic$ApiResult
      // 1f3: astore 9
      // 1f5: aload 13
      // 1f7: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$4 Ljava/lang/Object;
      // 1fa: checkcast android/content/Context
      // 1fd: astore 6
      // 1ff: aload 13
      // 201: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$3 Ljava/lang/Object;
      // 204: checkcast java/lang/String
      // 207: astore 4
      // 209: aload 13
      // 20b: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$2 Ljava/lang/Object;
      // 20e: checkcast java/lang/String
      // 211: astore 3
      // 212: aload 13
      // 214: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$1 Ljava/lang/Object;
      // 217: checkcast java/lang/String
      // 21a: astore 2
      // 21b: aload 13
      // 21d: getfield com/leadaxe/lxbox/appfunctions/AssistantBridge$call$1.L$0 Ljava/lang/Object;
      // 220: checkcast android/content/Context
      // 223: astore 1
      // 224: nop
      // 225: aload 12
      // 227: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 22a: aload 12
      // 22c: pop
      // 22d: goto 07e
      // 230: ldc "AssistantBridge"
      // 232: lload 10
      // 234: invokedynamic makeConcatWithConstants (J)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "Dart side not ready after \u0001ms, giving up" ]
      // 239: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;)I
      // 23c: pop
      // 23d: aload 0
      // 23e: aload 6
      // 240: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 243: aload 6
      // 245: invokespecial com/leadaxe/lxbox/appfunctions/AssistantBridge.notifyOpenApp (Landroid/content/Context;)V
      // 248: new com/leadaxe/lxbox/appfunctions/AssistantError
      // 24b: dup
      // 24c: ldc "app_not_open"
      // 24e: ldc "L×Box is not open. Open the app and repeat."
      // 250: invokespecial com/leadaxe/lxbox/appfunctions/AssistantError.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 253: athrow
      // 254: new kotlin/NoWhenBranchMatchedException
      // 257: dup
      // 258: invokespecial kotlin/NoWhenBranchMatchedException.<init> ()V
      // 25b: athrow
      // 25c: astore 7
      // 25e: getstatic com/leadaxe/lxbox/vpn/UiHold.INSTANCE Lcom/leadaxe/lxbox/vpn/UiHold;
      // 261: aload 6
      // 263: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 266: aload 6
      // 268: invokevirtual com/leadaxe/lxbox/vpn/UiHold.callFinished (Landroid/content/Context;)V
      // 26b: aload 7
      // 26d: athrow
      // 26e: new java/lang/IllegalStateException
      // 271: dup
      // 272: ldc "call to 'resume' before 'invoke' with coroutine"
      // 274: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 277: athrow
   }

   private final Object invoke(String method, String path, String body, Continuation<? super AssistantLogic.ApiResult> $completion) {
      LxContinuationImpl $continuation;
      label46: {

         $continuation = new LxContinuationImpl($completion) {
            // $VF: synthetic field

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return AssistantBridge.this.invoke(null, null, null, (Continuation<? super AssistantLogic.ApiResult>)this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            var10000 = UiCalls.INSTANCE;
            Pair[] var6 = new Pair[]{TuplesKt.to("method", method), TuplesKt.to("path", path), TuplesKt.to("body", body)};
            Map var10002 = MapsKt.mapOf(var6);
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(method);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(path);
            $continuation.L$2 = SpillingKt.nullOutSpilledVariable(body);
            $continuation.label = 1;
            var10000 = UiCalls.invoke$default((UiCalls)var10000, "assistantCall", var10002, 30000L, 0L, $continuation, 8, null);
            if (var10000 == var10) {
               return var10;
            }
            break;
         case 1:
            body = (String)$continuation.L$2;
            path = (String)$continuation.L$1;
            method = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      UiCalls.Outcome outcome = (UiCalls.Outcome)var10000;
      if (Intrinsics.areEqual(outcome, UiCalls.Outcome.NotDelivered.INSTANCE)) {
         var10000 = null;
      } else {
         if (Intrinsics.areEqual(outcome, UiCalls.Outcome.TimedOut.INSTANCE)) {
            throw new AssistantError("core_error", "L×Box did not answer in time. Repeat the request.");
         }

         if (!(outcome instanceof UiCalls.Outcome.Answered)) {
            throw new NoWhenBranchMatchedException();
         }

         UiCalls.Reply r = ((UiCalls.Outcome.Answered)outcome).getReply();
         if (r instanceof UiCalls.Reply.Ok) {
            var10000 = AssistantLogic.INSTANCE.parseBridgeReply(((UiCalls.Reply.Ok)r).getValue());
            if (var10000 == null) {
               throw new AssistantError("core_error", "L×Box returned an unexpected answer.");
            }
         } else {
            if (r instanceof UiCalls.Reply.Error) {
               Log.w("AssistantBridge", "assistantCall error: " + ((UiCalls.Reply.Error)r).getCode());
               throw new AssistantError("core_error", "L×Box returned an unexpected answer.");
            }

            if (!Intrinsics.areEqual(r, UiCalls.Reply.NotImplemented.INSTANCE)) {
               throw new NoWhenBranchMatchedException();
            }

            var10000 = null;
         }
      }

      return var10000;
   }

   private final void openApp(Context ctx) {
      AssistantBridge var2 = this;

      Object $this$openApp_u24lambda_u240_1;
      try {
         $this$openApp_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_AssistantBridge$openApp$1_1_100_0 = 0;
         ctx.startActivity($this$openApp_u24lambda_u240_1.launchIntent(ctx));
         $this$openApp_u24lambda_u240_1 = (AssistantBridge)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var6) {
         $this$openApp_u24lambda_u240_1 = (AssistantBridge)KotlinResult.ok(ResultKt.createFailure(var6));
      }

      Throwable var10000 = KotlinResult.exceptionOrNull($this$openApp_u24lambda_u240_1);
      if (var10000 != null) {
         $this$openApp_u24lambda_u240_1 = var10000;
         int $i$a$_onFailure_AssistantBridge$openApp$2_3_102_0 = 0;
         Log.w("AssistantBridge", "startActivity failed: " + $this$openApp_u24lambda_u240_1.getClass().getSimpleName());
      }
   }

   private final Intent launchIntent(Context ctx) {
      Intent var10000 = new Intent(ctx, MainActivity.class)
         .setAction("android.intent.action.MAIN")
         .addCategory("android.intent.category.LAUNCHER")
         .addFlags(268435456);
      Intrinsics.checkNotNullExpressionValue(var10000, "addFlags(...)");
      return var10000;
   }

   private final void notifyOpenApp(Context ctx) {
      AssistantBridge var2 = this;

      Object $this$notifyOpenApp_u24lambda_u240_1;
      try {
         $this$notifyOpenApp_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_AssistantBridge$notifyOpenApp$1_1_114_0 = 0;
         NotificationManagerCompat var10000 = NotificationManagerCompat.from(ctx);
         Intrinsics.checkNotNullExpressionValue(var10000, "from(...)");
         NotificationManagerCompat nm_1 = var10000;
         if (!nm_1.areNotificationsEnabled()) {
            return;
         }

         if (VERSION.SDK_INT >= 26) {
            NotificationChannel channel_1 = new NotificationChannel("lxbox_assistant", L10n.INSTANCE.str(ctx, string.assistant_channel_name), 3);
            var10000 = (NotificationManagerCompat)ctx.getSystemService("notification");
            Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager)var10000).createNotificationChannel(channel_1);
         }

         PendingIntent tap_1 = PendingIntent.getActivity(ctx, 7501, $this$notifyOpenApp_u24lambda_u240_1.launchIntent(ctx), 201326592);
         Notification var14 = new Builder(ctx, "lxbox_assistant")
            .setSmallIcon(17301551)
            .setContentTitle(L10n.INSTANCE.str(ctx, string.assistant_open_app_title))
            .setContentIntent(tap_1)
            .setAutoCancel(true)
            .build();
         Intrinsics.checkNotNullExpressionValue(var14, "build(...)");
         Notification n_1 = var14;
         nm_1.notify(7501, n_1);
         $this$notifyOpenApp_u24lambda_u240_1 = (AssistantBridge)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var8) {
         $this$notifyOpenApp_u24lambda_u240_1 = (AssistantBridge)KotlinResult.ok(ResultKt.createFailure(var8));
      }

      Throwable var15 = KotlinResult.exceptionOrNull($this$notifyOpenApp_u24lambda_u240_1);
      if (var15 != null) {
         $this$notifyOpenApp_u24lambda_u240_1 = var15;
         int $i$a$_onFailure_AssistantBridge$notifyOpenApp$2_3_137_0 = 0;
         Log.w("AssistantBridge", "notify failed: " + $this$notifyOpenApp_u24lambda_u240_1.getClass().getSimpleName());
      }
   }

   // $VF: synthetic class
      public static final class WhenMappings {
      // $VF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[AssistantLogic.BridgeStep.values().length];

         try {
            var0[AssistantLogic.BridgeStep.LAUNCH.ordinal()] = 1;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[AssistantLogic.BridgeStep.WAIT.ordinal()] = 2;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[AssistantLogic.BridgeStep.GIVE_UP.ordinal()] = 3;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
