package com.leadaxe.lxbox.appfunctions;

import com.leadaxe.lxbox.support.LxContinuationImpl;

import com.leadaxe.lxbox.support.LxSuspendLambda1;
import com.leadaxe.lxbox.support.LxSuspendLambda2;

import android.content.Context;
import android.net.VpnService;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.appfunctions.AppFunctionAppUnknownException;
import androidx.appfunctions.AppFunctionDeclaration;
import androidx.appfunctions.AppFunctionDisabledException;
import androidx.appfunctions.AppFunctionElementNotFoundException;
import androidx.appfunctions.AppFunctionInvalidArgumentException;
import androidx.appfunctions.AppFunctionLimitExceededException;
import androidx.appfunctions.AppFunctionNotSupportedException;
import androidx.appfunctions.AppFunctionPermissionRequiredException;
import androidx.appfunctions.AppFunctionService;
import com.leadaxe.lxbox.vpn.BootReceiver;
import com.leadaxe.lxbox.vpn.BoxApplication;
import com.leadaxe.lxbox.vpn.BoxVpnService;
import com.leadaxe.lxbox.vpn.ConfigManager;
import com.leadaxe.lxbox.vpn.TunnelState;
import com.leadaxe.lxbox.vpn.VpnStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@RequiresApi(36)
@SourceDebugExtension({"SMAP\nLxBoxAppFunctions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LxBoxAppFunctions.kt\ncom/leadaxe/lxbox/appfunctions/LxBoxAppFunctions\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,312:1\n1586#2:313\n1661#2,3:314\n*S KotlinDebug\n*F\n+ 1 LxBoxAppFunctions.kt\ncom/leadaxe/lxbox/appfunctions/LxBoxAppFunctions\n*L\n182#1:313\n182#1:314,3\n*E\n"})
public abstract class LxBoxAppFunctions extends AppFunctionService {
   @NotNull
   private static final LxBoxAppFunctions.Companion Companion = new LxBoxAppFunctions.Companion(null);
   @Deprecated
   @NotNull
   public static final String TAG = "LxBoxAppFunctions";

   @AppFunctionDeclaration(
      isDescribedByKDoc = true,
      isEnabled = false
   )
   @Nullable
   public final Object startVpn(@NotNull Continuation<? super VpnState> $completion) {
      return this.held((Function1)(new LxSuspendLambda1(null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  var10000 = LxBoxAppFunctions.this;
                  Continuation var10001 = (Continuation)this;
                  this.label = 1;
                  var10000 = ((LxBoxAppFunctions)var10000).startVpnNow(var10001);
                  if (var10000 == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return var10000;
         }

         public final Continuation<Unit> create(Continuation<?> $completion) {
            return (Continuation<Unit>)(Continuation<?>)this;
         }

         public final Object invoke(Continuation<? super VpnState> p1) {
            return this.invokeSuspend(Unit.INSTANCE);
         }
      }), $completion);
   }

   private final Object startVpnNow(Continuation<? super VpnState> $completion) {
      this.ensureEnabled();
      Context ctx = this.getApplicationContext();
      BoxApplication.Companion var10000 = BoxApplication.Companion;
      Intrinsics.checkNotNull(ctx);
      var10000.initialize(ctx);
      boolean needsConsent = BootReceiver.Companion.hasTun(ctx) && VpnService.prepare(ctx) != null;
      AppFunctionsLogic.StartDecision decision = AppFunctionsLogic.INSTANCE
         .decideStart(TunnelState.INSTANCE.getStatus(), needsConsent, AppFunctionsLogic.INSTANCE.hasConfig(ConfigManager.INSTANCE.load()));
      Log.d(
         "LxBoxAppFunctions",
         "startVpn: " + Reflection.getOrCreateKotlinClass(decision.getClass()).getSimpleName() + ", status=" + TunnelState.INSTANCE.getStatus()
      );
      if (Intrinsics.areEqual(decision, AppFunctionsLogic.StartDecision.AlreadyRunning.INSTANCE)) {
         return this.current();
      } else if (Intrinsics.areEqual(decision, AppFunctionsLogic.StartDecision.NoPermission.INSTANCE)) {
         throw new AppFunctionPermissionRequiredException("VPN permission is not granted. Open L×Box and connect once.");
      } else if (Intrinsics.areEqual(decision, AppFunctionsLogic.StartDecision.NoConfig.INSTANCE)) {
         throw new AppFunctionElementNotFoundException("No configuration. Open L×Box and add a server.");
      } else if (!Intrinsics.areEqual(decision, AppFunctionsLogic.StartDecision.Start.INSTANCE)) {
         throw new NoWhenBranchMatchedException();
      } else {
         BoxVpnService.Companion.start(ctx);
         return this.awaitSettled(VpnStatus.Started, $completion);
      }
   }

   @AppFunctionDeclaration(
      isDescribedByKDoc = true,
      isEnabled = false
   )
   @Nullable
   public final Object stopVpn(@NotNull Continuation<? super VpnState> $completion) {
      return this.held((Function1)(new LxSuspendLambda1(null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  var10000 = LxBoxAppFunctions.this;
                  Continuation var10001 = (Continuation)this;
                  this.label = 1;
                  var10000 = ((LxBoxAppFunctions)var10000).stopVpnNow(var10001);
                  if (var10000 == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return var10000;
         }

         public final Continuation<Unit> create(Continuation<?> $completion) {
            return (Continuation<Unit>)(Continuation<?>)this;
         }

         public final Object invoke(Continuation<? super VpnState> p1) {
            return this.invokeSuspend(Unit.INSTANCE);
         }
      }), $completion);
   }

   private final Object stopVpnNow(Continuation<? super VpnState> $completion) {
      this.ensureEnabled();
      Log.d("LxBoxAppFunctions", "stopVpn: status=" + TunnelState.INSTANCE.getStatus());
      if (TunnelState.INSTANCE.getStatus() == VpnStatus.Stopped) {
         return this.current();
      } else {
         BoxVpnService.Companion var10000 = BoxVpnService.Companion;
         Context var10001 = this.getApplicationContext();
         Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
         var10000.stop(var10001);
         return this.awaitSettled(VpnStatus.Stopped, $completion);
      }
   }

   @AppFunctionDeclaration(
      isDescribedByKDoc = true,
      isEnabled = false
   )
   @Nullable
   public final Object getVpnStatus(@NotNull Continuation<? super VpnState> $completion) {
      return this.held((Function1)(new LxSuspendLambda1(null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  var10000 = LxBoxAppFunctions.this;
                  Continuation var10001 = (Continuation)this;
                  this.label = 1;
                  var10000 = ((LxBoxAppFunctions)var10000).getVpnStatusNow(var10001);
                  if (var10000 == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return var10000;
         }

         public final Continuation<Unit> create(Continuation<?> $completion) {
            return (Continuation<Unit>)(Continuation<?>)this;
         }

         public final Object invoke(Continuation<? super VpnState> p1) {
            return this.invokeSuspend(Unit.INSTANCE);
         }
      }), $completion);
   }

   private final Object getVpnStatusNow(Continuation<? super VpnState> $completion) {
      this.ensureEnabled();
      return this.current();
   }

   @AppFunctionDeclaration(
      isDescribedByKDoc = true,
      isEnabled = false
   )
   @Nullable
   public final Object listExits(@NotNull final String direction, @Nullable final String query, @NotNull Continuation<? super ExitList> $completion) {
      LxContinuationImpl $continuation;
      label20: {

         $continuation = new LxContinuationImpl($completion) {
            // $VF: synthetic field

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return LxBoxAppFunctions.this.listExits(null, null, (Continuation<? super ExitList>)this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            this.ensureEnabled();
            Function1 var10001 = (Function1)(new LxSuspendLambda1(null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  Object var10000;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        var10000 = AssistantCore.INSTANCE;
                        Context var10001 = LxBoxAppFunctions.this.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
                        String var10002 = direction;
                        String var10003 = query;
                        Continuation var10004 = (Continuation)this;
                        this.label = 1;
                        var10000 = (AssistantCore)var10000.listExits(var10001, var10002, var10003, var10004);
                        if (var10000 == var2) {
                           return var2;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        var10000 = (AssistantCore)$result;
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  return var10000;
               }

               public final Continuation<Unit> create(Continuation<?> $completion) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(Continuation<? super Map<String, ? extends Object>> p1) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            });
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(direction);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(query);
            $continuation.label = 1;
            var10000 = this.assistant(var10001, $continuation);
            if (var10000 == var7) {
               return var7;
            }
            break;
         case 1:
            query = (String)$continuation.L$1;
            direction = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Map m = (Map)var10000;
      return new ExitList(
         LxBoxAppFunctionsKt.access$str(m, "direction"),
         LxBoxAppFunctionsKt.access$strs(m, "exits"),
         LxBoxAppFunctionsKt.access$int(m, "total"),
         LxBoxAppFunctionsKt.access$bool(m, "truncated")
      );
   }

   @AppFunctionDeclaration(
      isDescribedByKDoc = true,
      isEnabled = false
   )
   @Nullable
   public final Object checkUrl(@NotNull final String url, @Nullable final String appPackage, @NotNull Continuation<? super UrlCheckReport> $completion) {
      LxContinuationImpl $continuation;
      label20: {

         $continuation = new LxContinuationImpl($completion) {
            // $VF: synthetic field

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return LxBoxAppFunctions.this.checkUrl(null, null, (Continuation<? super UrlCheckReport>)this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            this.ensureEnabled();
            Function1 var10001 = (Function1)(new LxSuspendLambda1(null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  Object var10000;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        var10000 = AssistantCore.INSTANCE;
                        Context var10001 = LxBoxAppFunctions.this.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
                        String var10002 = url;
                        String var10003 = appPackage;
                        Continuation var10004 = (Continuation)this;
                        this.label = 1;
                        var10000 = (AssistantCore)var10000.checkUrl(var10001, var10002, var10003, var10004);
                        if (var10000 == var2) {
                           return var2;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        var10000 = (AssistantCore)$result;
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  return var10000;
               }

               public final Continuation<Unit> create(Continuation<?> $completion) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(Continuation<? super Map<String, ? extends Object>> p1) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            });
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(url);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(appPackage);
            $continuation.label = 1;
            var10000 = this.assistant(var10001, $continuation);
            if (var10000 == var8) {
               return var8;
            }
            break;
         case 1:
            appPackage = (String)$continuation.L$1;
            url = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Map m = (Map)var10000;
      Map route = LxBoxAppFunctionsKt.access$sub(m, "route");
      return new UrlCheckReport(
         LxBoxAppFunctionsKt.access$str(m, "outcome"),
         LxBoxAppFunctionsKt.access$str(m, "failed_stage"),
         LxBoxAppFunctionsKt.access$str(m, "error"),
         LxBoxAppFunctionsKt.access$int(m, "http_status"),
         LxBoxAppFunctionsKt.access$int(m, "elapsed_ms"),
         new RouteInfo(
            LxBoxAppFunctionsKt.access$str(route, "direction"),
            LxBoxAppFunctionsKt.access$str(route, "exit"),
            LxBoxAppFunctionsKt.access$bool(route, "direct"),
            LxBoxAppFunctionsKt.access$bool(route, "blocked")
         ),
         LxBoxAppFunctionsKt.access$strs(m, "findings"),
         LxBoxAppFunctionsKt.access$str(m, "advice")
      );
   }

   @AppFunctionDeclaration(
      isDescribedByKDoc = true,
      isEnabled = false
   )
   @Nullable
   public final Object checkExit(@NotNull final String direction, @NotNull Continuation<? super ExitCheck> $completion) {
      LxContinuationImpl $continuation;
      label20: {

         $continuation = new LxContinuationImpl($completion) {
            // $VF: synthetic field

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return LxBoxAppFunctions.this.checkExit(null, (Continuation<? super ExitCheck>)this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            this.ensureEnabled();
            Function1 var10001 = (Function1)(new LxSuspendLambda1(null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  Object var10000;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        var10000 = AssistantCore.INSTANCE;
                        Context var10001 = LxBoxAppFunctions.this.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
                        String var10002 = direction;
                        Continuation var10003 = (Continuation)this;
                        this.label = 1;
                        var10000 = (AssistantCore)var10000.checkExit(var10001, var10002, var10003);
                        if (var10000 == var2) {
                           return var2;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        var10000 = (AssistantCore)$result;
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  return var10000;
               }

               public final Continuation<Unit> create(Continuation<?> $completion) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(Continuation<? super Map<String, ? extends Object>> p1) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            });
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(direction);
            $continuation.label = 1;
            var10000 = this.assistant(var10001, $continuation);
            if (var10000 == var6) {
               return var6;
            }
            break;
         case 1:
            direction = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Map m = (Map)var10000;
      return new ExitCheck(
         LxBoxAppFunctionsKt.access$str(m, "outcome"),
         LxBoxAppFunctionsKt.access$str(m, "country"),
         LxBoxAppFunctionsKt.access$str(m, "ip"),
         LxBoxAppFunctionsKt.access$str(m, "exit"),
         LxBoxAppFunctionsKt.access$str(m, "error")
      );
   }

   @AppFunctionDeclaration(
      isDescribedByKDoc = true,
      isEnabled = false
   )
   @Nullable
   public final Object findApps(@NotNull final String query, @NotNull Continuation<? super List<AppMatch>> $completion) {
      LxContinuationImpl $continuation;
      label29: {

         $continuation = new LxContinuationImpl($completion) {
            // $VF: synthetic field

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return LxBoxAppFunctions.this.findApps(null, (Continuation<? super List<AppMatch>>)this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var16 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            this.ensureEnabled();
            Function1 var10001 = (Function1)(new LxSuspendLambda1(null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  Object var10000;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        var10000 = AssistantCore.INSTANCE;
                        Context var10001 = LxBoxAppFunctions.this.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
                        String var10002 = query;
                        Continuation var10003 = (Continuation)this;
                        this.label = 1;
                        var10000 = (AssistantCore)var10000.findApps(var10001, var10002, var10003);
                        if (var10000 == var2) {
                           return var2;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        var10000 = (AssistantCore)$result;
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  return var10000;
               }

               public final Continuation<Unit> create(Continuation<?> $completion) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(Continuation<? super List<? extends Map<String, ? extends Object>>> p1) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            });
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(query);
            $continuation.label = 1;
            var10000 = this.assistant(var10001, $continuation);
            if (var10000 == var16) {
               return var16;
            }
            break;
         case 1:
            query = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      List list = (List)var10000;
      Iterable $this$map_1 = list;
      int $i$f$map_1_182 = 0;
      var destination_2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_1, 10));
      int $i$f$mapTo_2_313 = 0;

      for (Object item_2 : $this$map_1) {
         Map var11 = (Map)item_2;
         int $i$a$_map_LxBoxAppFunctions$findApps$2_3_315_0 = 0;
         destination_2.add(new AppMatch(LxBoxAppFunctionsKt.access$str(var11, "package"), LxBoxAppFunctionsKt.access$str(var11, "label")));
      }

      return (List)destination_2;
   }

   @AppFunctionDeclaration(
      isDescribedByKDoc = true,
      isEnabled = false
   )
   @Nullable
   public final Object selectExit(@NotNull final String direction, @NotNull final String exit, @NotNull Continuation<? super ExitSelection> $completion) {
      LxContinuationImpl $continuation;
      label20: {

         $continuation = new LxContinuationImpl($completion) {
            // $VF: synthetic field

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return LxBoxAppFunctions.this.selectExit(null, null, (Continuation<? super ExitSelection>)this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            this.ensureEnabled();
            Function1 var10001 = (Function1)(new LxSuspendLambda1(null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  Object var10000;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        var10000 = AssistantCore.INSTANCE;
                        Context var10001 = LxBoxAppFunctions.this.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
                        String var10002 = direction;
                        String var10003 = exit;
                        Continuation var10004 = (Continuation)this;
                        this.label = 1;
                        var10000 = (AssistantCore)var10000.selectExit(var10001, var10002, var10003, var10004);
                        if (var10000 == var2) {
                           return var2;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        var10000 = (AssistantCore)$result;
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  return var10000;
               }

               public final Continuation<Unit> create(Continuation<?> $completion) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(Continuation<? super Map<String, ? extends Object>> p1) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            });
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(direction);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(exit);
            $continuation.label = 1;
            var10000 = this.assistant(var10001, $continuation);
            if (var10000 == var7) {
               return var7;
            }
            break;
         case 1:
            exit = (String)$continuation.L$1;
            direction = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Map m = (Map)var10000;
      return new ExitSelection(
         LxBoxAppFunctionsKt.access$str(m, "direction"), LxBoxAppFunctionsKt.access$str(m, "exit"), LxBoxAppFunctionsKt.access$bool(m, "changed")
      );
   }

   @AppFunctionDeclaration(
      isDescribedByKDoc = true,
      isEnabled = false
   )
   @Nullable
   public final Object getApiHelp(@NotNull Continuation<? super ApiResponse> $completion) {
      LxContinuationImpl $continuation;
      label20: {

         $continuation = new LxContinuationImpl($completion) {
            // $VF: synthetic field

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return LxBoxAppFunctions.this.getApiHelp((Continuation<? super ApiResponse>)this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            this.ensureEnabled();
            Function1 var10001 = (Function1)(new LxSuspendLambda1(null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  Object var10000;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        var10000 = AssistantBridge.INSTANCE;
                        Context var10001 = LxBoxAppFunctions.this.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
                        Continuation var10005 = (Continuation)this;
                        this.label = 1;
                        var10000 = (AssistantBridge)var10000.call(var10001, "GET", "/assistant/help", null, var10005);
                        if (var10000 == var2) {
                           return var2;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        var10000 = (AssistantBridge)$result;
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  return var10000;
               }

               public final Continuation<Unit> create(Continuation<?> $completion) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(Continuation<? super AssistantLogic.ApiResult> p1) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            });
            $continuation.label = 1;
            var10000 = this.assistant(var10001, $continuation);
            if (var10000 == var5) {
               return var5;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      AssistantLogic.ApiResult r = (AssistantLogic.ApiResult)var10000;
      return new ApiResponse(r.getStatus(), r.getBody());
   }

   @AppFunctionDeclaration(
      isDescribedByKDoc = true,
      isEnabled = false
   )
   @Nullable
   public final Object callApi(
      @NotNull final String method, @NotNull final String path, @Nullable final String body, @NotNull Continuation<? super ApiResponse> $completion
   ) {
      LxContinuationImpl $continuation;
      label20: {

         $continuation = new LxContinuationImpl($completion) {
            // $VF: synthetic field

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return LxBoxAppFunctions.this.callApi(null, null, null, (Continuation<? super ApiResponse>)this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            this.ensureEnabled();
            Function1 var10001 = (Function1)(new LxSuspendLambda1(null) {
               Object L$0;
               Object L$1;
               int label;

               public final Object invokeSuspend(Object $result) {
                  Object var13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  Object var10000;
                  switch (this.label) {
                     case 0: {
                        ResultKt.throwOnFailure($result);
                        Pair var2 = AssistantLogic.INSTANCE.validateApiCall(method, path);
                        String m = (String)var2.component1();
                        String p = (String)var2.component2();
                        var10000 = AssistantBridge.INSTANCE;
                        Context var10001 = LxBoxAppFunctions.this.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
                        String var10002 = m;
                        String var10003 = p;
                        String var10004;
                        if (body != null) {
                           String var5 = body;
                           Context var9 = var10001;
                           AssistantBridge var8 = (AssistantBridge)var10000;
                           int $i$a$_takeIf_LxBoxAppFunctions$callApi$r$1$1_1_232_0 = 0;
                           boolean var12 = !StringsKt.isBlank(var5);
                           var10000 = var8;
                           var10001 = var9;
                           var10002 = m;
                           var10003 = p;
                           var10004 = var12 ? var5 : null;
                        } else {
                           var10004 = null;
                        }

                        Continuation var10005 = (Continuation)this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(m);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(p);
                        this.label = 1;
                        var10000 = (AssistantBridge)var10000.call(var10001, var10002, var10003, var10004, var10005);
                        if (var10000 == var13) {
                           return var13;
                        }
                        break;
                     }
                     case 1: {
                        String p = (String)this.L$1;
                        String m = (String)this.L$0;
                        ResultKt.throwOnFailure($result);
                        var10000 = (AssistantBridge)$result;
                        break;
                     }
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  return var10000;
               }

               public final Continuation<Unit> create(Continuation<?> $completion) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(Continuation<? super AssistantLogic.ApiResult> p1) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            });
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(method);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(path);
            $continuation.L$2 = SpillingKt.nullOutSpilledVariable(body);
            $continuation.label = 1;
            var10000 = this.assistant(var10001, $continuation);
            if (var10000 == var8) {
               return var8;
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

      AssistantLogic.ApiResult r = (AssistantLogic.ApiResult)var10000;
      return new ApiResponse(r.getStatus(), r.getBody());
   }

   private final <T> Object assistant(final Function1<? super Continuation<? super T>, ? extends Object> block, Continuation<? super T> $completion) {
      return this.held((Function1<? super Continuation<? super T>, ? extends Object>)(new LxSuspendLambda1(null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  var10000 = LxBoxAppFunctions.this;
                  Function1 var10001 = block;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  var10000 = ((LxBoxAppFunctions)var10000).assistantNow(var10001, var10002);
                  if (var10000 == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return var10000;
         }

         public final Continuation<Unit> create(Continuation<?> $completion) {
            return (Continuation<Unit>)(Continuation<?>)this;
         }

         public final Object invoke(Continuation<? super T> p1) {
            return this.invokeSuspend(Unit.INSTANCE);
         }
      }), $completion);
   }

   private final <T> Object held(Function1<? super Continuation<? super T>, ? extends Object> param1, Continuation<? super T> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1064)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:565)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 2
      // 01: instanceof com/leadaxe/lxbox/appfunctions/LxBoxAppFunctions$held$1
      // 04: ifeq 27
      // 07: aload 2
      // 08: checkcast com/leadaxe/lxbox/appfunctions/LxBoxAppFunctions$held$1
      // 0b: astore 6
      // 0d: aload 6
      // 0f: getfield com/leadaxe/lxbox/appfunctions/LxBoxAppFunctions$held$1.label I
      // 12: ldc -2147483648
      // 14: iand
      // 15: ifeq 27
      // 18: aload 6
      // 1a: dup
      // 1b: getfield com/leadaxe/lxbox/appfunctions/LxBoxAppFunctions$held$1.label I
      // 1e: ldc -2147483648
      // 20: isub
      // 21: putfield com/leadaxe/lxbox/appfunctions/LxBoxAppFunctions$held$1.label I
      // 24: goto 32
      // 27: new com/leadaxe/lxbox/appfunctions/LxBoxAppFunctions$held$1
      // 2a: dup
      // 2b: aload 0
      // 2c: aload 2
      // 2d: invokespecial com/leadaxe/lxbox/appfunctions/LxBoxAppFunctions$held$1.<init> (Lcom/leadaxe/lxbox/appfunctions/LxBoxAppFunctions;Lkotlin/coroutines/Continuation;)V
      // 30: astore 6
      // 32: aload 6
      // 34: getfield com/leadaxe/lxbox/appfunctions/LxBoxAppFunctions$held$1.result Ljava/lang/Object;
      // 37: astore 5
      // 39: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 3c: astore 7
      // 3e: aload 6
      // 40: getfield com/leadaxe/lxbox/appfunctions/LxBoxAppFunctions$held$1.label I
      // 43: tableswitch 122 0 1 21 65
      // 58: aload 5
      // 5a: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 5d: getstatic com/leadaxe/lxbox/vpn/BgLifecycle.INSTANCE Lcom/leadaxe/lxbox/vpn/BgLifecycle;
      // 60: invokevirtual com/leadaxe/lxbox/vpn/BgLifecycle.hold ()V
      // 63: nop
      // 64: aload 1
      // 65: aload 6
      // 67: aload 6
      // 69: aload 1
      // 6a: invokestatic kotlin/coroutines/jvm/internal/SpillingKt.nullOutSpilledVariable (Ljava/lang/Object;)Ljava/lang/Object;
      // 6d: putfield com/leadaxe/lxbox/appfunctions/LxBoxAppFunctions$held$1.L$0 Ljava/lang/Object;
      // 70: aload 6
      // 72: bipush 1
      // 73: putfield com/leadaxe/lxbox/appfunctions/LxBoxAppFunctions$held$1.label I
      // 76: invokeinterface kotlin/jvm/functions/Function1.invoke (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 7b: dup
      // 7c: aload 7
      // 7e: if_acmpne 95
      // 81: aload 7
      // 83: areturn
      // 84: aload 6
      // 86: getfield com/leadaxe/lxbox/appfunctions/LxBoxAppFunctions$held$1.L$0 Ljava/lang/Object;
      // 89: checkcast kotlin/jvm/functions/Function1
      // 8c: astore 1
      // 8d: nop
      // 8e: aload 5
      // 90: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 93: aload 5
      // 95: astore 3
      // 96: getstatic com/leadaxe/lxbox/vpn/BgLifecycle.INSTANCE Lcom/leadaxe/lxbox/vpn/BgLifecycle;
      // 99: aload 0
      // 9a: invokevirtual com/leadaxe/lxbox/appfunctions/LxBoxAppFunctions.getApplicationContext ()Landroid/content/Context;
      // 9d: dup
      // 9e: ldc "getApplicationContext(...)"
      // a0: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // a3: invokevirtual com/leadaxe/lxbox/vpn/BgLifecycle.release (Landroid/content/Context;)V
      // a6: aload 3
      // a7: areturn
      // a8: astore 4
      // aa: getstatic com/leadaxe/lxbox/vpn/BgLifecycle.INSTANCE Lcom/leadaxe/lxbox/vpn/BgLifecycle;
      // ad: aload 0
      // ae: invokevirtual com/leadaxe/lxbox/appfunctions/LxBoxAppFunctions.getApplicationContext ()Landroid/content/Context;
      // b1: dup
      // b2: ldc "getApplicationContext(...)"
      // b4: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // b7: invokevirtual com/leadaxe/lxbox/vpn/BgLifecycle.release (Landroid/content/Context;)V
      // ba: aload 4
      // bc: athrow
      // bd: new java/lang/IllegalStateException
      // c0: dup
      // c1: ldc_w "call to 'resume' before 'invoke' with coroutine"
      // c4: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // c7: athrow
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private final <T> Object assistantNow(Function1<? super Continuation<? super T>, ? extends Object> block, Continuation<? super T> $completion) {
      LxContinuationImpl $continuation;
      label77: {

         $continuation = new LxContinuationImpl($completion) {
            // $VF: synthetic field

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return LxBoxAppFunctions.this.assistantNow(null, (Continuation<? super T>)this);
            }
         };
      }

      AssistantError e;
      String var10000;
      label71: {
         label70: {
            Object $result = $continuation.result;
            Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  BoxApplication.Companion var14 = BoxApplication.Companion;
                  Context var10001 = this.getApplicationContext();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
                  var14.initialize(var10001);

                  try {
                     $continuation.L$0 = SpillingKt.nullOutSpilledVariable(block);
                     $continuation.label = 1;
                     var10000 = (String)block.invoke($continuation);
                  } catch (AssistantError var10) {
                     e = var10;
                     Log.d("LxBoxAppFunctions", "assistant error: " + var10.getCode());
                     var10000 = var10.getMessage();
                     if (var10000 != null) {
                        break label71;
                     }
                     break label70;
                  }

                  if (var10000 == var8) {
                     return var8;
                  }
                  break;
               case 1:
                  block = (Function1)$continuation.L$0;

                  try {
                     ResultKt.throwOnFailure($result);
                     var10000 = (String)$result;
                     break;
                  } catch (AssistantError var11) {
                     e = var11;
                     Log.d("LxBoxAppFunctions", "assistant error: " + var11.getCode());
                     var10000 = var11.getMessage();
                     if (var10000 != null) {
                        break label71;
                     }
                     break label70;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               return var10000;
            } catch (AssistantError var9) {
               e = var9;
               Log.d("LxBoxAppFunctions", "assistant error: " + var9.getCode());
               var10000 = var9.getMessage();
               if (var10000 != null) {
                  break label71;
               }
            }
         }

         var10000 = "";
      }

      String msg = var10000;
      String var5 = e.getCode();
      switch (var5.hashCode()) {
         case 3035641:
            if (var5.equals("busy")) {
               throw (Throwable)(new AppFunctionLimitExceededException(msg));
            }
            break;
         case 17818629:
            if (var5.equals("invalid_argument")) {
               throw (Throwable)(new AppFunctionInvalidArgumentException(msg));
            }
            break;
         case 662244260:
            if (var5.equals("vpn_off")) {
               throw (Throwable)(new AppFunctionNotSupportedException(msg));
            }
            break;
         case 1373277332:
            if (var5.equals("app_not_open")) {
               throw (Throwable)(new AppFunctionNotSupportedException(msg));
            }
            break;
         case 1615526678:
            if (var5.equals("not_found")) {
               throw (Throwable)(new AppFunctionElementNotFoundException(msg));
            }
      }

      throw (Throwable)(new AppFunctionAppUnknownException(msg));
   }

   private final void ensureEnabled() {
      BootReceiver.Companion var10000 = BootReceiver.Companion;
      Context var10001 = this.getApplicationContext();
      Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
      if (!var10000.isAppFunctionsEnabled(var10001)) {
         throw new AppFunctionDisabledException("AI assistant control is turned off in L×Box settings.");
      }
   }

   private final VpnState current() {
      return new VpnState(AppFunctionsLogic.INSTANCE.statusValue(TunnelState.INSTANCE.getStatus()));
   }

   private final Object awaitSettled(final VpnStatus target, Continuation<? super VpnState> $completion) {
      LxContinuationImpl $continuation;
      label20: {

         $continuation = new LxContinuationImpl($completion) {
            // $VF: synthetic field

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return LxBoxAppFunctions.this.awaitSettled(null, (Continuation<? super VpnState>)this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            final BooleanRef seenTransient = new BooleanRef();
            Function2 var10001 = (Function2)(new LxSuspendLambda2(null) {
               Object L$0;
               int label;

               // $VF: Irreducible bytecode was duplicated to produce valid code
               public final Object invokeSuspend(Object $result) {
                  Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        break;
                     case 1:
                        VpnStatus s = (VpnStatus)this.L$0;
                        ResultKt.throwOnFailure($result);
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  Continuation var10001;
                  do {
                     VpnStatus s = TunnelState.INSTANCE.getStatus();
                     if (AppFunctionsLogic.INSTANCE.isTransient(s)) {
                        seenTransient.element = true;
                     }

                     if (AppFunctionsLogic.INSTANCE.isSettled(s, target, seenTransient.element)) {
                        return Unit.INSTANCE;
                     }

                     var10001 = (Continuation)this;
                     this.L$0 = SpillingKt.nullOutSpilledVariable(s);
                     this.label = 1;
                  } while (DelayKt.delay(200L, var10001) != var3);

                  return var3;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            });
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(target);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(seenTransient);
            $continuation.label = 1;
            if (TimeoutKt.withTimeoutOrNull(15000L, var10001, $continuation) == var6) {
               return var6;
            }
            break;
         }
         case 1: {
            BooleanRef seenTransient = (BooleanRef)$continuation.L$1;
            target = (VpnStatus)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return this.current();
   }

   // $VF: synthetic method
   public static final Object access$assistant(LxBoxAppFunctions $this, Function1 block, Continuation $completion) {
      return $this.assistant(block, $completion);
   }

      private static final class Companion {
      private Companion() {
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }
}
