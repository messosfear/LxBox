package com.leadaxe.lxbox.support;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/** Continuation with the state-machine fields the Kotlin compiler generates in subclasses. */
public abstract class LxContinuationImpl extends ContinuationImpl {
    public Object result;
    public int label;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public Object L$10;
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public long J$0;
    public long J$1;
    public long J$2;
    public long J$3;
    public long J$4;
    public float F$0;
    public double D$0;

    @SuppressWarnings("unchecked")
    public LxContinuationImpl(Continuation<?> completion) {
        super((Continuation<Object>) completion);
    }
}
