package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.LxContinuationImpl;

import com.leadaxe.lxbox.support.LxSuspendLambda1;
import com.leadaxe.lxbox.support.LxSuspendLambda2;

import com.leadaxe.lxbox.support.KotlinResult;

import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build.VERSION;
import android.util.Log;
import io.nekohasekai.libbox.InterfaceUpdateListener;
import java.net.NetworkInterface;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.Job.DefaultImpls;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nDefaultNetworkMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultNetworkMonitor.kt\ncom/leadaxe/lxbox/vpn/DefaultNetworkMonitor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"})
public final class DefaultNetworkMonitor {
   @NotNull
   public static final DefaultNetworkMonitor INSTANCE = new DefaultNetworkMonitor();
   private static final long RESET_DEBOUNCE_MS = 1500L;
   @Nullable
   private static Network defaultNetwork;
   @Nullable
   private static InterfaceUpdateListener listener;
   @Nullable
   private static CoroutineScope scope;
   @Nullable
   private static Function0<Unit> onNetworkSwitch;
   @Nullable
   private static volatile String lastIfName;
   @Nullable
   private static Job resetJob;

   private DefaultNetworkMonitor() {
   }

   @Nullable
   public final Network getDefaultNetwork() {
      return defaultNetwork;
   }

   public final void setDefaultNetwork(@Nullable Network var1) {
      defaultNetwork = var1;
   }

   @Nullable
   public final Object start(@NotNull CoroutineScope scope, @NotNull Function0<Unit> onNetworkSwitch, @NotNull Continuation<? super Unit> $completion) {
      LxContinuationImpl $continuation;
      label50: {

         $continuation = new LxContinuationImpl($completion) {
            // $VF: synthetic field

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return DefaultNetworkMonitor.this.start(null, null, (Continuation<? super Unit>)this);
            }
         };
      }

      DefaultNetworkListener var10000;
      label53: {
         Object $result = $continuation.result;
         Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               DefaultNetworkMonitor.scope = scope;
               DefaultNetworkMonitor.onNetworkSwitch = onNetworkSwitch;
               if (VERSION.SDK_INT >= 23) {
                  var10000 = BoxApplication.Companion.getConnectivity().getActiveNetwork();
                  if (var10000 != null) {
                     Network var4 = (Network)var10000;
                     int $i$a$_takeUnless_DefaultNetworkMonitor$start$2_1_46_0 = 0;
                     var10000 = !this.isVpn(var4) ? var4 : null;
                  } else {
                     var10000 = null;
                  }
               } else {
                  var10000 = null;
               }

               defaultNetwork = (Network)var10000;
               this.logDefaultNetwork("init", defaultNetwork);
               var10000 = DefaultNetworkListener.INSTANCE;
               Function1 var10002 = (p0) -> DefaultNetworkMonitor.start$lambda$0(p0);
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(scope);
               $continuation.L$1 = SpillingKt.nullOutSpilledVariable(onNetworkSwitch);
               $continuation.label = 1;
               if (((DefaultNetworkListener)var10000).start(this, var10002, $continuation) == var9) {
                  return var9;
               }
               break;
            case 1:
               onNetworkSwitch = (Function0)$continuation.L$1;
               scope = (CoroutineScope)$continuation.L$0;
               ResultKt.throwOnFailure($result);
               break;
            case 2:
               onNetworkSwitch = (Function0)$continuation.L$1;
               scope = (CoroutineScope)$continuation.L$0;
               ResultKt.throwOnFailure($result);
               var10000 = (DefaultNetworkListener)$result;
               break label53;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         if (defaultNetwork != null || VERSION.SDK_INT >= 23) {
            return Unit.INSTANCE;
         }

         var10000 = DefaultNetworkListener.INSTANCE;
         $continuation.L$0 = SpillingKt.nullOutSpilledVariable(scope);
         $continuation.L$1 = SpillingKt.nullOutSpilledVariable(onNetworkSwitch);
         $continuation.label = 2;
         var10000 = (DefaultNetworkListener)var10000.get($continuation);
         if (var10000 == var9) {
            return var9;
         }
      }

      defaultNetwork = (Network)var10000;
      return Unit.INSTANCE;
   }

   @Nullable
   public final Object stop(@NotNull Continuation<? super Unit> $completion) {
      LxContinuationImpl $continuation;
      label25: {

         $continuation = new LxContinuationImpl($completion) {
            // $VF: synthetic field

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return DefaultNetworkMonitor.this.stop((Continuation<? super Unit>)this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            DefaultNetworkListener var10000 = DefaultNetworkListener.INSTANCE;
            $continuation.label = 1;
            if (var10000.stop(this, $continuation) == var4) {
               return var4;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      if (resetJob != null) {
         DefaultImpls.cancel(resetJob, null);
      }

      resetJob = null;
      onNetworkSwitch = null;
      lastIfName = null;
      scope = null;
      listener = null;
      return Unit.INSTANCE;
   }

   public final void setListener(@Nullable InterfaceUpdateListener listener) {
      DefaultNetworkMonitor.listener = listener;
      if (listener != null) {
         this.notifySync(defaultNetwork, listener);
      }
   }

   private final void notifySync(Network network, InterfaceUpdateListener listener) {
      DefaultNetworkMonitor var3 = this;

      Object $this$notifySync_u24lambda_u240_1;
      try {
         $this$notifySync_u24lambda_u240_1 = var3;
         int $i$a$_runCatching_DefaultNetworkMonitor$notifySync$1_1_89_0 = 0;
         if (network == null) {
            listener.updateDefaultInterface("", -1, false, false);
         } else {
            String var10000;
            label60: {
               LinkProperties linkProps_1 = BoxApplication.Companion.getConnectivity().getLinkProperties(network);
               if (linkProps_1 != null) {
                  var10000 = linkProps_1.getInterfaceName();
                  if (var10000 != null) {
                     break label60;
                  }
               }

               var10000 = "";
            }

            String ifName_1 = var10000;
            if (ifName_1.length() == 0) {
               listener.updateDefaultInterface("", -1, false, false);
            } else {
               int attempt_1 = 0;

               while (true) {
                  if (attempt_1 >= 10) {
                     listener.updateDefaultInterface("", -1, false, false);
                     break;
                  }

                  try {
                     NetworkInterface var20 = NetworkInterface.getByName(ifName_1);
                     if (var20 != null) {
                        NetworkInterface ni_1 = var20;
                        lastIfName = ifName_1;
                        listener.updateDefaultInterface(ifName_1, ni_1.getIndex(), $this$notifySync_u24lambda_u240_1.isMetered(network), false);
                        break;
                     }
                  } catch (Exception var11) {
                     Thread.sleep(50L);
                  }

                  attempt_1++;
               }
            }
         }

         $this$notifySync_u24lambda_u240_1 = (DefaultNetworkMonitor)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var12) {
         $this$notifySync_u24lambda_u240_1 = (DefaultNetworkMonitor)KotlinResult.ok(ResultKt.createFailure(var12));
      }

      Throwable var21 = KotlinResult.exceptionOrNull($this$notifySync_u24lambda_u240_1);
      if (var21 != null) {
         $this$notifySync_u24lambda_u240_1 = var21;
         int $i$a$_onFailure_DefaultNetworkMonitor$notifySync$2_3_111_0 = 0;
         Log.e("LxBoxNet", "notifySync failed (fail-safe empty interface)", (Throwable)$this$notifySync_u24lambda_u240_1);
         DefaultNetworkMonitor var16 = INSTANCE;

         try {
            int $i$a$_runCatching_DefaultNetworkMonitor$notifySync$2$1_4_113_3 = 0;
            listener.updateDefaultInterface("", -1, false, false);
            Object var18 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var10) {
            Object var17 = KotlinResult.ok(ResultKt.createFailure(var10));
         }
      }
   }

   private final void checkUpdate(Network network) {
      if (listener != null) {
         final InterfaceUpdateListener l = listener;
         if (scope != null) {
            CoroutineScope s = scope;
            if (network == null) {
               BuildersKt.launch(
                  s, (CoroutineContext)Dispatchers.getIO(), null, (Function2)(new LxSuspendLambda2(null) {
                     int label;
                     // $VF: synthetic field
                     private Object L$0;

                     public final Object invokeSuspend(Object $result) {
                        CoroutineScope $this$launch = (CoroutineScope)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              InterfaceUpdateListener var4 = l;

                              try {
                                 int $i$a$_runCatching_DefaultNetworkMonitor$checkUpdate$1$1_1_125_0 = 0;
                                 var4.updateDefaultInterface("", -1, false, false);
                                 Object var8 = KotlinResult.ok(Unit.INSTANCE);
                              } catch (Throwable var7) {
                                 Object var5 = KotlinResult.ok(ResultKt.createFailure(var7));
                              }

                              return Unit.INSTANCE;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        this.L$0 = value;
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        this.L$0 = p1;
                  return this.invokeSuspend(Unit.INSTANCE);
                     }
                  }));
            } else {
               this.logDefaultNetwork("update", network);
               LinkProperties linkProps = BoxApplication.Companion.getConnectivity().getLinkProperties(network);
               if (linkProps != null) {
                  String var10000 = linkProps.getInterfaceName();
                  if (var10000 != null) {
                     final String ifName = var10000;

                     for (int attempt = 0; attempt < 10; attempt++) {
                        try {
                           NetworkInterface var10 = NetworkInterface.getByName(ifName);
                           if (var10 != null) {
                              final NetworkInterface ni = var10;
                              this.maybeResetOnSwitch(ifName, s);
                              lastIfName = ifName;
                              final boolean metered = this.isMetered(network);
                              BuildersKt.launch(
                                 s,
                                 (CoroutineContext)Dispatchers.getIO(),
                                 null,
                                 (Function2)(new LxSuspendLambda2(null) {
                                    int label;
                                    // $VF: synthetic field
                                    private Object L$0;

                                    public final Object invokeSuspend(Object $result) {
                                       CoroutineScope $this$launch = (CoroutineScope)this.L$0;
                                       IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                       switch (this.label) {
                                          case 0:
                                             ResultKt.throwOnFailure($result);
                                             InterfaceUpdateListener var4 = l;
                                             String var5 = ifName;
                                             NetworkInterface var6 = ni;
                                             boolean var7x = metered;

                                             try {
                                                int $i$a$_runCatching_DefaultNetworkMonitor$checkUpdate$2$1_1_139_0 = 0;
                                                var4.updateDefaultInterface(var5, var6.getIndex(), var7x, false);
                                                Object var11 = KotlinResult.ok(Unit.INSTANCE);
                                             } catch (Throwable var10) {
                                                Object var8 = KotlinResult.ok(ResultKt.createFailure(var10));
                                             }

                                             return Unit.INSTANCE;
                                          default:
                                             throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                       }
                                    }

                                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                       this.L$0 = value;
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

                                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                       this.L$0 = p1;
                  return this.invokeSuspend(Unit.INSTANCE);
                                    }
                                 }));
                              return;
                           }
                        } catch (Exception var9) {
                           Thread.sleep(100L);
                        }
                     }

                     return;
                  }
               }
            }
         }
      }
   }

   private final void maybeResetOnSwitch(String newIfName, CoroutineScope s) {
      String prev = lastIfName;
      CharSequence var4 = prev;
      if (var4 != null && var4.length() != 0 && newIfName.length() != 0 && !Intrinsics.areEqual(prev, newIfName)) {
         if (resetJob != null) {
            DefaultImpls.cancel(resetJob, null);
         }

         resetJob = BuildersKt.launch(
            s, (CoroutineContext)Dispatchers.getIO(), null, (Function2)(new LxSuspendLambda2(null) {
               int label;
               // $VF: synthetic field
               private Object L$0;

               public final Object invokeSuspend(Object $result) {
                  CoroutineScope $this$launch = (CoroutineScope)this.L$0;
                  Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        Continuation var10001 = (Continuation)this;
                        this.L$0 = $this$launch;
                        this.label = 1;
                        if (DelayKt.delay(1500L, var10001) == var6) {
                           return var6;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  try {
                     int $i$a$_runCatching_DefaultNetworkMonitor$maybeResetOnSwitch$1$1_1_162_0 = 0;
                     Function0 var10000 = DefaultNetworkMonitor.onNetworkSwitch;
                     Unit var9;
                     if (var10000 != null) {
                        var10000.invoke();
                        var9 = Unit.INSTANCE;
                     } else {
                        var9 = null;
                     }

                     Object var8 = KotlinResult.ok(var9);
                  } catch (Throwable var7) {
                     Object var4x = KotlinResult.ok(ResultKt.createFailure(var7));
                  }

                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  this.L$0 = value;
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  this.L$0 = p1;
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            }));
      }
   }

   private final boolean isMetered(Network network) {
      DefaultNetworkMonitor var2 = this;

      Object $this$isMetered_u24lambda_u240_1;
      try {
         $this$isMetered_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_DefaultNetworkMonitor$isMetered$1_1_171_0 = 0;
         NetworkCapabilities var5 = BoxApplication.Companion.getConnectivity().getNetworkCapabilities(network);
         $this$isMetered_u24lambda_u240_1 = (DefaultNetworkMonitor)KotlinResult.ok(var5 != null ? !var5.hasCapability(11) : false);
      } catch (Throwable var6) {
         $this$isMetered_u24lambda_u240_1 = (DefaultNetworkMonitor)KotlinResult.ok(ResultKt.createFailure(var6));
      }

      Boolean var9 = false;
      return (Boolean)(KotlinResult.isFailure($this$isMetered_u24lambda_u240_1) ? var9 : $this$isMetered_u24lambda_u240_1);
   }

   private final boolean isVpn(Network network) {
      NetworkCapabilities var2 = BoxApplication.Companion.getConnectivity().getNetworkCapabilities(network);
      return var2 != null ? var2.hasTransport(4) : false;
   }

   private final void logDefaultNetwork(String where, Network network) {
      DefaultNetworkMonitor var3 = this;

      try {
         DefaultNetworkMonitor $this$logDefaultNetwork_u24lambda_u240_1 = var3;
         int $i$a$_runCatching_DefaultNetworkMonitor$logDefaultNetwork$1_1_201_0 = 0;
         if (network == null) {
            Log.i("LxBoxNet", "[" + where + "] defaultNetwork=null");
            return;
         }

         String var10000;
         label21: {
            LinkProperties var6 = BoxApplication.Companion.getConnectivity().getLinkProperties(network);
            if (var6 != null) {
               String var7 = var6.getInterfaceName();
               if (var7 != null) {
                  var10000 = var7;
                  break label21;
               }
            }

            var10000 = "?";
         }

         String ifName_1 = var10000;
         $this$logDefaultNetwork_u24lambda_u240_1 = (DefaultNetworkMonitor)KotlinResult.ok(
            Log.i("LxBoxNet", "[" + where + "] defaultNetwork iface=" + ifName_1 + " vpn=" + $this$logDefaultNetwork_u24lambda_u240_1.isVpn(network))
         );
      } catch (Throwable var9) {
         Object var4 = KotlinResult.ok(ResultKt.createFailure(var9));
      }
   }

   private static final Unit start$lambda$0(Network it) {
      defaultNetwork = it;
      INSTANCE.checkUpdate(it);
      return Unit.INSTANCE;
   }
}
