package com.leadaxe.lxbox.support;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/** Anonymous base for Kotlin suspend lambdas of arity 2 (decompiled as bare interfaces). */
public abstract class LxSuspendLambda2 extends SuspendLambda implements Function2 {
    @SuppressWarnings("unchecked")
    public LxSuspendLambda2(Continuation<?> completion) {
        super(2, (Continuation<Object>) completion);
    }
}
