package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.LxSuspendLambda1;
import com.leadaxe.lxbox.support.LxSuspendLambda2;

import com.leadaxe.lxbox.support.KotlinResult;

import android.net.DnsResolver;
import android.net.Network;
import android.net.DnsResolver.Callback;
import android.net.DnsResolver.DnsException;
import android.os.CancellationSignal;
import android.os.Build.VERSION;
import android.system.ErrnoException;
import androidx.annotation.RequiresApi;
import io.nekohasekai.libbox.ExchangeContext;
import io.nekohasekai.libbox.LocalDNSTransport;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorsKt;
import org.jetbrains.annotations.NotNull;

public final class LocalResolver implements LocalDNSTransport {
   @NotNull
   public static final LocalResolver INSTANCE = new LocalResolver();
   private static final int RCODE_NXDOMAIN = 3;
   private static final int RCODE_SERVFAIL = 2;

   private LocalResolver() {
   }

   public boolean raw() {
      return VERSION.SDK_INT >= 29;
   }

   @RequiresApi(29)
   public void exchange(@NotNull final ExchangeContext ctx, @NotNull final byte[] message) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(message, "message");
      Network dn = DefaultNetworkMonitor.INSTANCE.getDefaultNetwork();
      if (dn == null) {
         ctx.errorCode(2);
      } else {
         final Network defaultNetwork = dn;
         BuildersKt.runBlocking(null, (Function2)(new LxSuspendLambda2(null) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     final ExchangeContext var2 = ctx;
                     Network var3 = defaultNetwork;
                     byte[] var4 = message;
                     this.L$0 = var2;
                     this.L$1 = var3;
                     this.L$2 = var4;
                     this.label = 1;
                     Continuation var5 = (Continuation)this;
                     SafeContinuation var6 = new SafeContinuation(IntrinsicsKt.intercepted(var5));
                     final Continuation continuation_2 = (Continuation)var6;
                     int $i$a$_suspendCoroutine_LocalResolver$exchange$1$1_2_56_0 = 0;
                     CancellationSignal signal_2 = new CancellationSignal();
                     var2.onCancel((p0) -> signal_2.cancel(p0));
                     var callback_2 = new Callback<byte[]>() {
                        public void onAnswer(byte[] answer, int rcode) {
                           Intrinsics.checkNotNullParameter(answer, "answer");
                           if (rcode == 0) {
                              var2.rawSuccess(answer);
                           } else {
                              var2.errorCode(rcode);
                           }

                           continuation_2.resumeWith(KotlinResult.ok(Unit.INSTANCE));
                        }

                        public void onError(DnsException error) {
                           Intrinsics.checkNotNullParameter(error, "error");
                           Throwable cause = error.getCause();
                           if (cause instanceof ErrnoException) {
                              var2.errnoCode(((ErrnoException)cause).errno);
                              continuation_2.resumeWith(KotlinResult.ok(Unit.INSTANCE));
                           } else {
                              ExtensionsKt.tryResumeWithException(continuation_2, (Throwable)error);
                           }
                        }
                     };
                     DnsResolver.getInstance().rawQuery(var3, var4, 1, ExecutorsKt.asExecutor(Dispatchers.getIO()), signal_2, callback_2);
                     Object var10000 = var6.getOrThrow();
                     if (var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended((Continuation)this);
                     }

                     if (var10000 == var11) {
                        return var11;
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

   public void lookup(@NotNull final ExchangeContext ctx, @NotNull final String network, @NotNull final String domain) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(network, "network");
      Intrinsics.checkNotNullParameter(domain, "domain");
      Network dn = DefaultNetworkMonitor.INSTANCE.getDefaultNetwork();
      if (dn == null) {
         ctx.errorCode(2);
      } else {
         final Network defaultNetwork = dn;
         BuildersKt.runBlocking(
            null,
            (Function2)(
               new LxSuspendLambda2(null) {
                  Object L$0;
                  Object L$1;
                  Object L$2;
                  Object L$3;
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     Object var20 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           if (VERSION.SDK_INT < 29) {
                              InetAddress[] var22;
                              try {
                                 var22 = defaultNetwork.getAllByName(domain);
                              } catch (UnknownHostException var21) {
                                 ctx.errorCode(3);
                                 return Unit.INSTANCE;
                              }

                              ExchangeContext var31 = ctx;
                              Intrinsics.checkNotNull(var22);
                              ExchangeContext var19 = var31;
                              int $i$f$mapNotNull_3_168 = 0;
                              var destination_4 = new ArrayList();
                              int $i$f$mapNotNullTo_4_174 = 0;
                              Object[] $this$forEach_5 = var22;
                              int $i$f$forEach_5_183 = 0;
                              int var28 = 0;

                              for (int var29 = var22.length; var28 < var29; var28++) {
                                 Object element_5 = $this$forEach_5[var28];
                                 int $i$a$_forEach_ArraysKt___ArraysKt$mapNotNullTo$1_6_184_4 = 0;
                                 int $i$a$_mapNotNull_LocalResolver$lookup$1$2_8_183_0 = 0;
                                 String var32 = element_5.getHostAddress();
                                 if (var32 != null) {
                                    Object it_6 = var32;
                                    int $i$a$_let_ArraysKt___ArraysKt$mapNotNullTo$1$1_7_185_6 = 0;
                                    destination_4.add(it_6);
                                 }
                              }

                              var19.success(CollectionsKt.joinToString$default((Iterable & List)destination_4, "\n", null, null, 0, null, null, 62, null));
                           } else {
                              final ExchangeContext answer = ctx;
                              String var3 = network;
                              Network var4 = defaultNetwork;
                              String var5 = domain;
                              this.L$0 = answer;
                              this.L$1 = var3;
                              this.L$2 = var4;
                              this.L$3 = var5;
                              this.label = 1;
                              Continuation var6 = (Continuation)this;
                              SafeContinuation var7 = new SafeContinuation(IntrinsicsKt.intercepted(var6));
                              final Continuation continuation_2 = (Continuation)var7;
                              int $i$a$_suspendCoroutine_LocalResolver$lookup$1$1_2_103_0 = 0;
                              CancellationSignal signal_2 = new CancellationSignal();
                              answer.onCancel((p0) -> signal_2.cancel(p0));
                              var callback_2 = new Callback<Collection<? extends InetAddress>>() {
                                 public void onAnswer(Collection<? extends InetAddress> answerx, int rcode) {
                                    Intrinsics.checkNotNullParameter(answer, "answer");
                                    if (rcode == 0) {
                                       Iterable var3x = (Iterable)answer;
                                       ExchangeContext var18 = answer;
                                       int $i$f$mapNotNull_1_113 = 0;
                                       var destination_2 = new ArrayList();
                                       int $i$f$mapNotNullTo_2_174 = 0;
                                       int $i$f$forEach_3_183 = 0;

                                       for (Object element_3 : var3x) {
                                          int $i$a$_forEach_CollectionsKt___CollectionsKt$mapNotNullTo$1_4_184_2 = 0;
                                          InetAddress it_6 = (InetAddress)element_3;
                                          int $i$a$_mapNotNull_LocalResolver$lookup$1$1$callback$1$onAnswer$1_6_183_0 = 0;
                                          String var10000 = it_6 != null ? it_6.getHostAddress() : null;
                                          if (var10000 != null) {
                                             Object it_4 = var10000;
                                             int $i$a$_let_CollectionsKt___CollectionsKt$mapNotNullTo$1$1_5_185_4 = 0;
                                             destination_2.add(it_4);
                                          }
                                       }

                                       var18.success(
                                          CollectionsKt.joinToString$default((Iterable & List)destination_2, "\n", null, null, 0, null, null, 62, null)
                                       );
                                    } else {
                                       answer.errorCode(rcode);
                                    }

                                    continuation_2.resumeWith(KotlinResult.ok(Unit.INSTANCE));
                                 }

                                 public void onError(DnsException error) {
                                    Intrinsics.checkNotNullParameter(error, "error");
                                    Throwable cause = error.getCause();
                                    if (cause instanceof ErrnoException) {
                                       answer.errnoCode(((ErrnoException)cause).errno);
                                       continuation_2.resumeWith(KotlinResult.ok(Unit.INSTANCE));
                                    } else {
                                       ExtensionsKt.tryResumeWithException(continuation_2, (Throwable)error);
                                    }
                                 }
                              };
                              Integer type_2 = StringsKt.endsWith$default(var3, "4", false, 2, null)
                                 ? Boxing.boxInt(1)
                                 : (StringsKt.endsWith$default(var3, "6", false, 2, null) ? Boxing.boxInt(28) : null);
                              if (type_2 != null) {
                                 DnsResolver.getInstance().query(var4, var5, type_2, 1, ExecutorsKt.asExecutor(Dispatchers.getIO()), signal_2, callback_2);
                              } else {
                                 DnsResolver.getInstance().query(var4, var5, 1, ExecutorsKt.asExecutor(Dispatchers.getIO()), signal_2, callback_2);
                              }

                              Object var10000 = var7.getOrThrow();
                              if (var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                 DebugProbesKt.probeCoroutineSuspended((Continuation)this);
                              }

                              if (var10000 == var20) {
                                 return var20;
                              }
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
               }
            ));
      }
   }
}
