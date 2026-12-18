package com.leadaxe.lxbox.appfunctions;

import com.leadaxe.lxbox.support.LxSuspendLambda1;
import com.leadaxe.lxbox.support.LxSuspendLambda2;

import android.os.CancellationSignal;
import androidx.annotation.RequiresApi;
import androidx.appfunctions.AppFunctionFunctionNotFoundException;
import androidx.appfunctions.ExecuteAppFunctionRequest;
import androidx.appfunctions.ExecuteAppFunctionResponse;
import androidx.appfunctions.internal.AppFunctionExecutionDispatcher;
import androidx.appfunctions.internal.AppFunctionInventory;
import androidx.appfunctions.internal.Dispatchers;
import androidx.appfunctions.metadata.AppFunctionMetadata;
import java.util.Map;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;

@RequiresApi(
   value = 36,
   api = 1
)
public final class LxBoxAppFunctionService extends LxBoxAppFunctions {
   @NotNull
   public static final LxBoxAppFunctionService.Companion Companion = new LxBoxAppFunctionService.Companion(null);
   private CoroutineScope scope;
   @NotNull
   public static final String FUNCTION_ID_START_VPN = "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#startVpn";
   @NotNull
   public static final String FUNCTION_ID_STOP_VPN = "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#stopVpn";
   @NotNull
   public static final String FUNCTION_ID_GET_VPN_STATUS = "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#getVpnStatus";
   @NotNull
   public static final String FUNCTION_ID_LIST_EXITS = "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#listExits";
   @NotNull
   public static final String FUNCTION_ID_CHECK_URL = "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#checkUrl";
   @NotNull
   public static final String FUNCTION_ID_CHECK_EXIT = "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#checkExit";
   @NotNull
   public static final String FUNCTION_ID_FIND_APPS = "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#findApps";
   @NotNull
   public static final String FUNCTION_ID_SELECT_EXIT = "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#selectExit";
   @NotNull
   public static final String FUNCTION_ID_GET_API_HELP = "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#getApiHelp";
   @NotNull
   public static final String FUNCTION_ID_CALL_API = "com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#callApi";

   public void onCreate() {
      super.onCreate();
      this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null).plus((CoroutineContext)Dispatchers.INSTANCE.getMain()));
   }

   public void onDestroy() {
      CoroutineScope var10000 = this.scope;
      if (this.scope == null) {
         Intrinsics.throwUninitializedPropertyAccessException("scope");
         var10000 = null;
      }

      CoroutineScopeKt.cancel(var10000, null);
      super.onDestroy();
   }

   public void onExecuteFunction(
      @NotNull final ExecuteAppFunctionRequest request,
      @NotNull AppFunctionMetadata metadata,
      @NotNull CancellationSignal cancellationSignal,
      @NotNull Consumer<ExecuteAppFunctionResponse> callback
   ) {
      Intrinsics.checkNotNullParameter(request, "request");
      Intrinsics.checkNotNullParameter(metadata, "metadata");
      Intrinsics.checkNotNullParameter(cancellationSignal, "cancellationSignal");
      Intrinsics.checkNotNullParameter(callback, "callback");
      CoroutineScope var10001 = this.scope;
      if (this.scope == null) {
         Intrinsics.throwUninitializedPropertyAccessException("scope");
         var10001 = null;
      }

      AppFunctionExecutionDispatcher.INSTANCE
         .dispatchExecuteAppFunction(
            var10001,
            request,
            metadata,
            cancellationSignal,
            callback,
            (Function2)(new LxSuspendLambda2(null) {
               int label;
               // $VF: synthetic field
               Object L$0;

               public final Object invokeSuspend(Object $result) {
                  Map parameters = (Map)this.L$0;
                  Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  Object var10000;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        String var3x = request.getFunctionIdentifier();
                        switch (var3x.hashCode()) {
                           case -2106987987:
                              if (!var3x.equals("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#checkUrl")) {
                                 throw new AppFunctionFunctionNotFoundException(request.getFunctionIdentifier() + " is not available");
                              }

                              var10000 = LxBoxAppFunctionService.this;
                              Object var28 = parameters.get("url");
                              Intrinsics.checkNotNull(var28, "null cannot be cast to non-null type kotlin.String");
                              var28 = (String)var28;
                              String var36 = (String)parameters.get("appPackage");
                              Continuation var39 = (Continuation)this;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(parameters);
                              this.label = 5;
                              var10000 = (LxBoxAppFunctionService)var10000.checkUrl((String)var28, var36, var39);
                              if (var10000 == var4) {
                                 return var4;
                              }

                              return var10000;
                           case -1724793364:
                              if (!var3x.equals("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#stopVpn")) {
                                 throw new AppFunctionFunctionNotFoundException(request.getFunctionIdentifier() + " is not available");
                              }

                              var10000 = LxBoxAppFunctionService.this;
                              Continuation var27 = (Continuation)this;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(parameters);
                              this.label = 2;
                              var10000 = (LxBoxAppFunctionService)var10000.stopVpn(var27);
                              if (var10000 == var4) {
                                 return var4;
                              }

                              return var10000;
                           case -1122158165:
                              if (!var3x.equals("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#getApiHelp")) {
                                 throw new AppFunctionFunctionNotFoundException(request.getFunctionIdentifier() + " is not available");
                              }

                              var10000 = LxBoxAppFunctionService.this;
                              Continuation var26 = (Continuation)this;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(parameters);
                              this.label = 9;
                              var10000 = (LxBoxAppFunctionService)var10000.getApiHelp(var26);
                              if (var10000 == var4) {
                                 return var4;
                              }

                              return var10000;
                           case -892589024:
                              if (!var3x.equals("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#checkExit")) {
                                 throw new AppFunctionFunctionNotFoundException(request.getFunctionIdentifier() + " is not available");
                              }

                              var10000 = LxBoxAppFunctionService.this;
                              Object var24 = parameters.get("direction");
                              Intrinsics.checkNotNull(var24, "null cannot be cast to non-null type kotlin.String");
                              var24 = (String)var24;
                              Continuation var35 = (Continuation)this;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(parameters);
                              this.label = 6;
                              var10000 = (LxBoxAppFunctionService)var10000.checkExit((String)var24, var35);
                              if (var10000 == var4) {
                                 return var4;
                              }

                              return var10000;
                           case -28660047:
                              if (!var3x.equals("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#findApps")) {
                                 throw new AppFunctionFunctionNotFoundException(request.getFunctionIdentifier() + " is not available");
                              }

                              var10000 = LxBoxAppFunctionService.this;
                              Object var22 = parameters.get("query");
                              Intrinsics.checkNotNull(var22, "null cannot be cast to non-null type kotlin.String");
                              var22 = (String)var22;
                              Continuation var34 = (Continuation)this;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(parameters);
                              this.label = 7;
                              var10000 = (LxBoxAppFunctionService)var10000.findApps((String)var22, var34);
                              if (var10000 == var4) {
                                 return var4;
                              }

                              return var10000;
                           case 708153142:
                              if (!var3x.equals("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#callApi")) {
                                 throw new AppFunctionFunctionNotFoundException(request.getFunctionIdentifier() + " is not available");
                              }

                              var10000 = LxBoxAppFunctionService.this;
                              Object var20 = parameters.get("method");
                              Intrinsics.checkNotNull(var20, "null cannot be cast to non-null type kotlin.String");
                              var20 = (String)var20;
                              Object var32 = parameters.get("path");
                              Intrinsics.checkNotNull(var32, "null cannot be cast to non-null type kotlin.String");
                              var32 = (String)var32;
                              String var38 = (String)parameters.get("body");
                              Continuation var10004 = (Continuation)this;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(parameters);
                              this.label = 10;
                              var10000 = (LxBoxAppFunctionService)var10000.callApi((String)var20, (String)var32, var38, var10004);
                              if (var10000 == var4) {
                                 return var4;
                              }

                              return var10000;
                           case 811961142:
                              if (!var3x.equals("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#getVpnStatus")) {
                                 throw new AppFunctionFunctionNotFoundException(request.getFunctionIdentifier() + " is not available");
                              }

                              var10000 = LxBoxAppFunctionService.this;
                              Continuation var19 = (Continuation)this;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(parameters);
                              this.label = 3;
                              var10000 = (LxBoxAppFunctionService)var10000.getVpnStatus(var19);
                              if (var10000 == var4) {
                                 return var4;
                              }

                              return var10000;
                           case 1280336288:
                              if (!var3x.equals("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#selectExit")) {
                                 throw new AppFunctionFunctionNotFoundException(request.getFunctionIdentifier() + " is not available");
                              }

                              var10000 = LxBoxAppFunctionService.this;
                              Object var17 = parameters.get("direction");
                              Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type kotlin.String");
                              var17 = (String)var17;
                              Object var30 = parameters.get("exit");
                              Intrinsics.checkNotNull(var30, "null cannot be cast to non-null type kotlin.String");
                              var30 = (String)var30;
                              Continuation var37 = (Continuation)this;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(parameters);
                              this.label = 8;
                              var10000 = (LxBoxAppFunctionService)var10000.selectExit((String)var17, (String)var30, var37);
                              if (var10000 == var4) {
                                 return var4;
                              }

                              return var10000;
                           case 1756257009:
                              if (!var3x.equals("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#listExits")) {
                                 throw new AppFunctionFunctionNotFoundException(request.getFunctionIdentifier() + " is not available");
                              }

                              var10000 = LxBoxAppFunctionService.this;
                              Object var15 = parameters.get("direction");
                              Intrinsics.checkNotNull(var15, "null cannot be cast to non-null type kotlin.String");
                              var15 = (String)var15;
                              String var10002 = (String)parameters.get("query");
                              Continuation var10003 = (Continuation)this;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(parameters);
                              this.label = 4;
                              var10000 = (LxBoxAppFunctionService)var10000.listExits((String)var15, var10002, var10003);
                              if (var10000 == var4) {
                                 return var4;
                              }

                              return var10000;
                           case 1967888408:
                              if (var3x.equals("com.leadaxe.lxbox.appfunctions.LxBoxAppFunctions#startVpn")) {
                                 var10000 = LxBoxAppFunctionService.this;
                                 Continuation var10001x = (Continuation)this;
                                 this.L$0 = SpillingKt.nullOutSpilledVariable(parameters);
                                 this.label = 1;
                                 var10000 = (LxBoxAppFunctionService)var10000.startVpn(var10001x);
                                 if (var10000 == var4) {
                                    return var4;
                                 }

                                 return var10000;
                              }

                              throw new AppFunctionFunctionNotFoundException(request.getFunctionIdentifier() + " is not available");
                           default:
                              throw new AppFunctionFunctionNotFoundException(request.getFunctionIdentifier() + " is not available");
                        }
                     case 1:
                        ResultKt.throwOnFailure($result);
                        var10000 = (LxBoxAppFunctionService)$result;
                        break;
                     case 2:
                        ResultKt.throwOnFailure($result);
                        var10000 = (LxBoxAppFunctionService)$result;
                        break;
                     case 3:
                        ResultKt.throwOnFailure($result);
                        var10000 = (LxBoxAppFunctionService)$result;
                        break;
                     case 4:
                        ResultKt.throwOnFailure($result);
                        var10000 = (LxBoxAppFunctionService)$result;
                        break;
                     case 5:
                        ResultKt.throwOnFailure($result);
                        var10000 = (LxBoxAppFunctionService)$result;
                        break;
                     case 6:
                        ResultKt.throwOnFailure($result);
                        var10000 = (LxBoxAppFunctionService)$result;
                        break;
                     case 7:
                        ResultKt.throwOnFailure($result);
                        var10000 = (LxBoxAppFunctionService)$result;
                        break;
                     case 8:
                        ResultKt.throwOnFailure($result);
                        var10000 = (LxBoxAppFunctionService)$result;
                        break;
                     case 9:
                        ResultKt.throwOnFailure($result);
                        var10000 = (LxBoxAppFunctionService)$result;
                        break;
                     case 10:
                        ResultKt.throwOnFailure($result);
                        var10000 = (LxBoxAppFunctionService)$result;
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  return var10000;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  this.L$0 = value;
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(Map<String, ? extends Object> p1, Continuation<Object> p2) {
                  this.L$0 = p1;
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            })
         );
   }

   @NotNull
   public AppFunctionInventory resolveInventory() {
      return new $LxBoxAppFunctions_AppFunctionInventory();
   }

      public static final class Companion {
      private Companion() {
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }
}
