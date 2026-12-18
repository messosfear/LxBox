package com.leadaxe.lxbox.support;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/** Anonymous base for Kotlin suspend lambdas of arity 1 (decompiled as bare interfaces). */
public abstract class LxSuspendLambda1 extends SuspendLambda implements Function1 {
    @SuppressWarnings("unchecked")
    public LxSuspendLambda1(Continuation<?> completion) {
        super(1, (Continuation<Object>) completion);
    }
}
