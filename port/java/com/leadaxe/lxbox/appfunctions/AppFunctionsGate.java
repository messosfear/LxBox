package com.leadaxe.lxbox.appfunctions;

import com.leadaxe.lxbox.support.LxSuspendLambda1;
import com.leadaxe.lxbox.support.LxSuspendLambda2;

import android.content.Context;
import android.os.Build.VERSION;
import androidx.annotation.RequiresApi;
import com.leadaxe.lxbox.vpn.BootReceiver;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;

public final class AppFunctionsGate {
   @NotNull
   public static final AppFunctionsGate INSTANCE = new AppFunctionsGate();
   @NotNull
   private static final String TAG = "AppFunctionsGate";
   @NotNull
   private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(
      SupervisorKt.SupervisorJob(null).plus((CoroutineContext)Dispatchers.getIO())
   );

   private AppFunctionsGate() {
   }

   public final void setEnabled(@NotNull Context ctx, final boolean enabled) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      final Context appCtx = ctx.getApplicationContext();
      BootReceiver.Companion var10000 = BootReceiver.Companion;
      Intrinsics.checkNotNull(appCtx);
      var10000.setAppFunctionsEnabled(appCtx, enabled);
      if (VERSION.SDK_INT >= 36) {
         BuildersKt.launch(scope, null, null, (Function2)(new LxSuspendLambda2(null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     AppFunctionsGate var10000x = AppFunctionsGate.INSTANCE;
                     Context var2 = appCtx;
                     Intrinsics.checkNotNull(var2);
                     boolean var10002 = enabled;
                     Continuation var10003 = (Continuation)this;
                     this.label = 1;
                     if (var10000x.applySystemState(var2, var10002, var10003) == var3) {
                        return var3;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (Continuation<Unit>)(Continuation<?>)this;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return this.invokeSuspend(Unit.INSTANCE);
            }
         }));
      }
   }

   @RequiresApi(36)
   private final Object applySystemState(Context param1, boolean param2, Continuation<? super Unit> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 3
      // 001: instanceof com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1
      // 004: ifeq 027
      // 007: aload 3
      // 008: checkcast com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1
      // 00b: astore 10
      // 00d: aload 10
      // 00f: getfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.label I
      // 012: ldc -2147483648
      // 014: iand
      // 015: ifeq 027
      // 018: aload 10
      // 01a: dup
      // 01b: getfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.label I
      // 01e: ldc -2147483648
      // 020: isub
      // 021: putfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.label I
      // 024: goto 032
      // 027: new com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1
      // 02a: dup
      // 02b: aload 0
      // 02c: aload 3
      // 02d: invokespecial com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.<init> (Lcom/leadaxe/lxbox/appfunctions/AppFunctionsGate;Lkotlin/coroutines/Continuation;)V
      // 030: astore 10
      // 032: aload 10
      // 034: getfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.result Ljava/lang/Object;
      // 037: astore 9
      // 039: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03c: astore 11
      // 03e: aload 10
      // 040: getfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.label I
      // 043: tableswitch 304 0 1 21 189
      // 058: aload 9
      // 05a: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 05d: iload 2
      // 05e: ifeq 065
      // 061: bipush 1
      // 062: goto 066
      // 065: bipush 2
      // 066: istore 4
      // 068: nop
      // 069: getstatic androidx/appfunctions/AppFunctionManager.Companion Landroidx/appfunctions/AppFunctionManager$Companion;
      // 06c: aload 1
      // 06d: invokevirtual androidx/appfunctions/AppFunctionManager$Companion.getInstance (Landroid/content/Context;)Landroidx/appfunctions/AppFunctionManager;
      // 070: astore 6
      // 072: goto 08a
      // 075: astore 7
      // 077: ldc "AppFunctionsGate"
      // 079: aload 7
      // 07b: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
      // 07e: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "AppFunctionManager unavailable: \u0001" ]
      // 083: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 086: pop
      // 087: aconst_null
      // 088: astore 6
      // 08a: aload 6
      // 08c: astore 5
      // 08e: aload 5
      // 090: ifnonnull 097
      // 093: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 096: areturn
      // 097: getstatic com/leadaxe/lxbox/appfunctions/AppFunctionsLogic.INSTANCE Lcom/leadaxe/lxbox/appfunctions/AppFunctionsLogic;
      // 09a: invokevirtual com/leadaxe/lxbox/appfunctions/AppFunctionsLogic.getFUNCTION_IDS ()Ljava/util/List;
      // 09d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0a2: astore 6
      // 0a4: aload 6
      // 0a6: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0ab: ifeq 159
      // 0ae: aload 6
      // 0b0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0b5: checkcast java/lang/String
      // 0b8: astore 7
      // 0ba: nop
      // 0bb: aload 5
      // 0bd: aload 7
      // 0bf: iload 4
      // 0c1: aload 10
      // 0c3: aload 10
      // 0c5: aload 1
      // 0c6: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 0c9: putfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.L$0 Ljava/lang/Object;
      // 0cc: aload 10
      // 0ce: aload 5
      // 0d0: putfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.L$1 Ljava/lang/Object;
      // 0d3: aload 10
      // 0d5: aload 6
      // 0d7: putfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.L$2 Ljava/lang/Object;
      // 0da: aload 10
      // 0dc: aload 7
      // 0de: putfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.L$3 Ljava/lang/Object;
      // 0e1: aload 10
      // 0e3: iload 2
      // 0e4: putfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.Z$0 Z
      // 0e7: aload 10
      // 0e9: iload 4
      // 0eb: putfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.I$0 I
      // 0ee: aload 10
      // 0f0: bipush 1
      // 0f1: putfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.label I
      // 0f4: invokevirtual androidx/appfunctions/AppFunctionManager.setAppFunctionEnabled (Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 0f7: dup
      // 0f8: aload 11
      // 0fa: if_acmpne 13c
      // 0fd: aload 11
      // 0ff: areturn
      // 100: aload 10
      // 102: getfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.I$0 I
      // 105: istore 4
      // 107: aload 10
      // 109: getfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.Z$0 Z
      // 10c: istore 2
      // 10d: aload 10
      // 10f: getfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.L$3 Ljava/lang/Object;
      // 112: checkcast java/lang/String
      // 115: astore 7
      // 117: aload 10
      // 119: getfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.L$2 Ljava/lang/Object;
      // 11c: checkcast java/util/Iterator
      // 11f: astore 6
      // 121: aload 10
      // 123: getfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.L$1 Ljava/lang/Object;
      // 126: checkcast androidx/appfunctions/AppFunctionManager
      // 129: astore 5
      // 12b: aload 10
      // 12d: getfield com/leadaxe/lxbox/appfunctions/AppFunctionsGate$applySystemState$1.L$0 Ljava/lang/Object;
      // 130: checkcast android/content/Context
      // 133: astore 1
      // 134: nop
      // 135: aload 9
      // 137: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 13a: aload 9
      // 13c: pop
      // 13d: goto 0a4
      // 140: astore 8
      // 142: ldc "AppFunctionsGate"
      // 144: aload 7
      // 146: iload 4
      // 148: aload 8
      // 14a: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
      // 14d: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "setAppFunctionEnabled(\u0001, \u0001) failed: \u0001" ]
      // 152: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 155: pop
      // 156: goto 0a4
      // 159: ldc "AppFunctionsGate"
      // 15b: iload 2
      // 15c: ifeq 164
      // 15f: ldc "enabled"
      // 161: goto 166
      // 164: ldc "disabled"
      // 166: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "app functions \u0001" ]
      // 16b: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;)I
      // 16e: pop
      // 16f: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 172: areturn
      // 173: new java/lang/IllegalStateException
      // 176: dup
      // 177: ldc "call to 'resume' before 'invoke' with coroutine"
      // 179: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 17c: athrow
   }
}
