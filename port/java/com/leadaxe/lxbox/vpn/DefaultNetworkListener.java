package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.LxContinuationImpl;

import com.leadaxe.lxbox.support.LxSuspendLambda1;
import com.leadaxe.lxbox.support.LxSuspendLambda2;

import com.leadaxe.lxbox.support.KotlinResult;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.ConnectivityManager.NetworkCallback;
import android.net.NetworkRequest.Builder;
import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.channels.ActorKt;
import kotlinx.coroutines.channels.ActorScope;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nDefaultNetworkListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultNetworkListener.kt\ncom/leadaxe/lxbox/vpn/DefaultNetworkListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
public final class DefaultNetworkListener {
   @NotNull
   public static final DefaultNetworkListener INSTANCE = new DefaultNetworkListener();
   @NotNull
   private static final SendChannel<DefaultNetworkListener.Msg> actor = ActorKt.actor(
      (CoroutineScope)GlobalScope.INSTANCE,
      (CoroutineContext)Dispatchers.getUnconfined(),
      0,
      null,
      null,
      (Function2)(new LxSuspendLambda2(null) {
         Object L$1;
         Object L$2;
         Object L$3;
         Object L$4;
         int label;
         // $VF: synthetic field
         private Object L$0;

         // $VF: Irreducible bytecode was duplicated to produce valid code
         public final Object invokeSuspend(Object $result) {
            ActorScope $this$actor = (ActorScope)this.L$0;
            Object var15 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Map listeners;
            ObjectRef network;
            ArrayList pending;
            ChannelIterator var6;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  listeners = new LinkedHashMap();
                  network = new ObjectRef();
                  pending = new ArrayList();
                  var6 = $this$actor.getChannel().iterator();
                  Continuation var10001 = (Continuation)this;
                  this.L$0 = SpillingKt.nullOutSpilledVariable($this$actor);
                  this.L$1 = listeners;
                  this.L$2 = network;
                  this.L$3 = pending;
                  this.L$4 = var6;
                  this.label = 1;
                  Object var10000 = var6.hasNext(var10001);
                  if (var10000 == var15) {
                     return var15;
                  }

                  if (!(Boolean)var10000) {
                     return Unit.INSTANCE;
                  }
                  break;
               case 1:
                  var6 = (ChannelIterator)this.L$4;
                  pending = (ArrayList)this.L$3;
                  network = (ObjectRef)this.L$2;
                  listeners = (Map)this.L$1;
                  ResultKt.throwOnFailure($result);
                  if (!(Boolean)$result) {
                     return Unit.INSTANCE;
                  }
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Object var34;
            do {
               DefaultNetworkListener.Msg msg = (DefaultNetworkListener.Msg)var6.next();
               if (msg instanceof DefaultNetworkListener.Msg.Start) {
                  if (listeners.isEmpty()) {
                     DefaultNetworkListener.INSTANCE.register();
                  }

                  listeners.put(((DefaultNetworkListener.Msg.Start)msg).getKey(), ((DefaultNetworkListener.Msg.Start)msg).getListener());
                  if (network.element != null) {
                     ((DefaultNetworkListener.Msg.Start)msg).getListener().invoke(network.element);
                  }
               } else if (msg instanceof DefaultNetworkListener.Msg.Get) {
                  if (network.element == null) {
                     pending.add(msg);
                  } else {
                     Boxing.boxBoolean(((DefaultNetworkListener.Msg.Get)msg).getResponse().complete(network.element));
                  }
               } else if (msg instanceof DefaultNetworkListener.Msg.Stop) {
                  if (!listeners.isEmpty() && listeners.remove(((DefaultNetworkListener.Msg.Stop)msg).getKey()) != null && listeners.isEmpty()) {
                     network.element = null;
                     DefaultNetworkListener.INSTANCE.unregister();
                  }
               } else if (msg instanceof DefaultNetworkListener.Msg.Put) {
                  network.element = ((DefaultNetworkListener.Msg.Put)msg).getNetwork();
                  Iterable $this$forEach_1 = pending;
                  int $i$f$forEach_1_48 = 0;

                  for (Object element_1 : $this$forEach_1) {
                     DefaultNetworkListener.Msg.Get it_2 = (DefaultNetworkListener.Msg.Get)element_1;
                     int $i$a$_forEach_DefaultNetworkListener$actor$1$1_2_108_0 = 0;
                     it_2.getResponse().complete(((DefaultNetworkListener.Msg.Put)msg).getNetwork());
                  }

                  pending.clear();
                  $this$forEach_1 = listeners.values();
                  $i$f$forEach_1_48 = 0;

                  for (Object element_3 : $this$forEach_1) {
                     Function1 it_4 = (Function1)element_3;
                     int $i$a$_forEach_DefaultNetworkListener$actor$1$2_4_110_0 = 0;
                     it_4.invoke(network.element);
                  }
               } else if (msg instanceof DefaultNetworkListener.Msg.Update) {
                  if (Intrinsics.areEqual(network.element, ((DefaultNetworkListener.Msg.Update)msg).getNetwork())) {
                     Iterable $this$forEach_5 = listeners.values();
                     int $i$f$forEach_5_52 = 0;

                     for (Object element_5 : $this$forEach_5) {
                        Function1 it_6 = (Function1)element_5;
                        int $i$a$_forEach_DefaultNetworkListener$actor$1$3_6_112_0 = 0;
                        it_6.invoke(network.element);
                     }
                  }
               } else {
                  if (!(msg instanceof DefaultNetworkListener.Msg.Lost)) {
                     throw new NoWhenBranchMatchedException();
                  }

                  if (Intrinsics.areEqual(network.element, ((DefaultNetworkListener.Msg.Lost)msg).getNetwork())) {
                     network.element = null;
                     Iterable $this$forEach_7 = listeners.values();
                     int $i$f$forEach_7_53 = 0;

                     for (Object element_7 : $this$forEach_7) {
                        Function1 it_8 = (Function1)element_7;
                        int $i$a$_forEach_DefaultNetworkListener$actor$1$4_8_114_0 = 0;
                        it_8.invoke(null);
                     }
                  }
               }

               Continuation var35 = (Continuation)this;
               this.L$0 = SpillingKt.nullOutSpilledVariable($this$actor);
               this.L$1 = listeners;
               this.L$2 = network;
               this.L$3 = pending;
               this.L$4 = var6;
               this.label = 1;
               var34 = var6.hasNext(var35);
               if (var34 == var15) {
                  return var15;
               }
            } while ((Boolean)var34);

            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            this.L$0 = value;
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

         public final Object invoke(ActorScope<DefaultNetworkListener.Msg> p1, Continuation<? super Unit> p2) {
            this.L$0 = p1;
                  return this.invokeSuspend(Unit.INSTANCE);
         }
      }));
   private static boolean fallback;
   private static final NetworkRequest request;
   @NotNull
   private static final Handler mainHandler;

   private DefaultNetworkListener() {
   }

   /** @deprecated */
   // $VF: synthetic method
   private static void getActor$annotations() {
   }

   @Nullable
   public final Object start(@NotNull Object key, @NotNull Function1<? super Network, Unit> listener, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = actor.send(new DefaultNetworkListener.Msg.Start(key, listener), $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object get(@NotNull Continuation<? super Network> $completion) {
      LxContinuationImpl $continuation;
      label35: {

         $continuation = new LxContinuationImpl($completion) {
            // $VF: synthetic field

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return DefaultNetworkListener.this.get((Continuation<? super Network>)this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      DefaultNetworkListener.Msg.Get var2;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            if (fallback) {
               Network var11 = BoxApplication.Companion.getConnectivity().getActiveNetwork();
               if (var11 == null) {
                  throw new IllegalStateException("missing default network".toString());
               }

               return var11;
            }

            var2 = new DefaultNetworkListener.Msg.Get();
            int $i$a$_also_DefaultNetworkListener$get$2_1_60_0 = 0;
            SendChannel var9 = actor;
            $continuation.L$0 = var2;
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(var2);
            $continuation.I$0 = $i$a$_also_DefaultNetworkListener$get$2_1_60_0;
            $continuation.label = 1;
            if (var9.send(var2, $continuation) == var7) {
               return var7;
            }
            break;
         }
         case 1: {
            int $i$a$_also_DefaultNetworkListener$get$2_1_60_0 = $continuation.I$0;
            DefaultNetworkListener.Msg.Get it_1 = (DefaultNetworkListener.Msg.Get)$continuation.L$1;
            var2 = (DefaultNetworkListener.Msg.Get)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            break;
         }
         case 2:
            ResultKt.throwOnFailure($result);
            return $result;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      CompletableDeferred var10 = var2.getResponse();
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.label = 2;
      Object var10000 = var10.await($continuation);
      return var10000 == var7 ? var7 : var10000;
   }

   @Nullable
   public final Object stop(@NotNull Object key, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = actor.send(new DefaultNetworkListener.Msg.Stop(key), $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   private final void register() {
      ConnectivityManager cm = BoxApplication.Companion.getConnectivity();
      if (VERSION.SDK_INT >= 31) {
         cm.registerBestMatchingNetworkCallback(request, DefaultNetworkListener.Callback.INSTANCE, mainHandler);
      } else if (VERSION.SDK_INT >= 28) {
         cm.requestNetwork(request, DefaultNetworkListener.Callback.INSTANCE, mainHandler);
      } else if (VERSION.SDK_INT >= 26) {
         cm.registerDefaultNetworkCallback(DefaultNetworkListener.Callback.INSTANCE, mainHandler);
      } else if (VERSION.SDK_INT >= 24) {
         cm.registerDefaultNetworkCallback(DefaultNetworkListener.Callback.INSTANCE);
      } else {
         try {
            fallback = false;
            cm.requestNetwork(request, DefaultNetworkListener.Callback.INSTANCE);
         } catch (RuntimeException var3) {
            fallback = true;
         }
      }
   }

   private final void unregister() {
      DefaultNetworkListener var1 = this;

      try {
         DefaultNetworkListener $this$unregister_u24lambda_u240_1 = var1;
         int $i$a$_runCatching_DefaultNetworkListener$unregister$1_1_104_0 = 0;
         BoxApplication.Companion.getConnectivity().unregisterNetworkCallback(DefaultNetworkListener.Callback.INSTANCE);
         $this$unregister_u24lambda_u240_1 = (DefaultNetworkListener)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var4) {
         Object var2 = KotlinResult.ok(ResultKt.createFailure(var4));
      }
   }

   static {
      Builder var0 = new Builder();
      int $i$a$_apply_DefaultNetworkListener$request$1_1_70_0 = 0;
      var0.addCapability(12);
      var0.addCapability(13);
      var0.addCapability(15);
      if (VERSION.SDK_INT == 23) {
         var0.removeCapability(16);
         var0.removeCapability(17);
      }

      request = var0.build();
      mainHandler = new Handler(Looper.getMainLooper());
   }

      private static final class Callback extends NetworkCallback {
      @NotNull
      public static final DefaultNetworkListener.Callback INSTANCE = new DefaultNetworkListener.Callback();

      public void onAvailable(@NotNull final Network network) {
         Intrinsics.checkNotNullParameter(network, "network");
         BuildersKt.runBlocking(null, (Function2)(new LxSuspendLambda2(null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     SendChannel var10000 = DefaultNetworkListener.actor;
                     DefaultNetworkListener.Msg.Put var10001 = new DefaultNetworkListener.Msg.Put(network);
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     if (var10000.send(var10001, var10002) == var2) {
                        return var2;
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

      public void onCapabilitiesChanged(@NotNull final Network network, @NotNull NetworkCapabilities caps) {
         Intrinsics.checkNotNullParameter(network, "network");
         Intrinsics.checkNotNullParameter(caps, "caps");
         BuildersKt.runBlocking(null, (Function2)(new LxSuspendLambda2(null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     SendChannel var10000 = DefaultNetworkListener.actor;
                     DefaultNetworkListener.Msg.Update var10001 = new DefaultNetworkListener.Msg.Update(network);
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     if (var10000.send(var10001, var10002) == var2) {
                        return var2;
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

      public void onLost(@NotNull final Network network) {
         Intrinsics.checkNotNullParameter(network, "network");
         BuildersKt.runBlocking(null, (Function2)(new LxSuspendLambda2(null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     SendChannel var10000 = DefaultNetworkListener.actor;
                     DefaultNetworkListener.Msg.Lost var10001 = new DefaultNetworkListener.Msg.Lost(network);
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     if (var10000.send(var10001, var10002) == var2) {
                        return var2;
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

      private abstract static sealed class Msg
      permits DefaultNetworkListener.Msg.Get,
      DefaultNetworkListener.Msg.Lost,
      DefaultNetworkListener.Msg.Put,
      DefaultNetworkListener.Msg.Start,
      DefaultNetworkListener.Msg.Stop,
      DefaultNetworkListener.Msg.Update {
      private Msg() {
      }

      // $VF: synthetic method
      public Msg(DefaultConstructorMarker $constructor_marker) {

this();

      }

            public static final class Get extends DefaultNetworkListener.Msg {
         @NotNull
         private final CompletableDeferred<Network> response = CompletableDeferredKt.CompletableDeferred(null);

         public Get() {

super(null);

         }

         @NotNull
         public final CompletableDeferred<Network> getResponse() {
            return this.response;
         }
      }

            public static final class Lost extends DefaultNetworkListener.Msg {
         @NotNull
         private final Network network;

         public Lost(@NotNull Network network) {

super(null);
            Intrinsics.checkNotNullParameter(network, "network");

            this.network = network;
         }

         @NotNull
         public final Network getNetwork() {
            return this.network;
         }
      }

            public static final class Put extends DefaultNetworkListener.Msg {
         @NotNull
         private final Network network;

         public Put(@NotNull Network network) {

super(null);
            Intrinsics.checkNotNullParameter(network, "network");

            this.network = network;
         }

         @NotNull
         public final Network getNetwork() {
            return this.network;
         }
      }

            public static final class Start extends DefaultNetworkListener.Msg {
         @NotNull
         private final Object key;
         @NotNull
         private final Function1<Network, Unit> listener;

         public Start(@NotNull Object key, @NotNull Function1<? super Network, Unit> listener) {

super(null);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(listener, "listener");

            this.key = key;
            this.listener = listener;
         }

         @NotNull
         public final Object getKey() {
            return this.key;
         }

         @NotNull
         public final Function1<Network, Unit> getListener() {
            return this.listener;
         }
      }

            public static final class Stop extends DefaultNetworkListener.Msg {
         @NotNull
         private final Object key;

         public Stop(@NotNull Object key) {

super(null);
            Intrinsics.checkNotNullParameter(key, "key");

            this.key = key;
         }

         @NotNull
         public final Object getKey() {
            return this.key;
         }
      }

            public static final class Update extends DefaultNetworkListener.Msg {
         @NotNull
         private final Network network;

         public Update(@NotNull Network network) {

super(null);
            Intrinsics.checkNotNullParameter(network, "network");

            this.network = network;
         }

         @NotNull
         public final Network getNetwork() {
            return this.network;
         }
      }
   }
}
