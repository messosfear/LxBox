package com.leadaxe.lxbox.support;

import kotlin.Result;

/** Java-accessible equivalents of the kotlin.Result value-class intrinsics. */
public final class KotlinResult {
    private KotlinResult() {
    }

    public static Object ok(Object value) {
        return value;
    }

    public static Object box(Object value) {
        return value;
    }

    public static boolean isFailure(Object value) {
        return value instanceof Result.Failure;
    }

    public static boolean isSuccess(Object value) {
        return !(value instanceof Result.Failure);
    }

    public static Throwable exceptionOrNull(Object value) {
        return value instanceof Result.Failure ? ((Result.Failure) value).exception : null;
    }
}
