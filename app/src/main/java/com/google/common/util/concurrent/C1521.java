package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractC1524;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import p077.C2938;
import p077.InterfaceC2924;

/* JADX INFO: renamed from: com.google.common.util.concurrent.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1521 extends AbstractC1523 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static <V> V m5395(Future<V> future) throws ExecutionException {
        C2938.m7902(future.isDone(), "Future was expected to be done: %s", future);
        return (V) C1534.m5403(future);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static <V> InterfaceFutureC1527<V> m5396(Throwable th) {
        C2938.m7895(th);
        return new AbstractC1524.C1525(th);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public static <V> InterfaceFutureC1527<V> m5397(V v) {
        return v == null ? AbstractC1524.C1526.f4798 : new AbstractC1524.C1526(v);
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static <I, O> InterfaceFutureC1527<O> m5398(InterfaceFutureC1527<I> interfaceFutureC1527, InterfaceC2924<? super I, ? extends O> interfaceC2924, Executor executor) {
        return AbstractRunnableC1513.m5388(interfaceFutureC1527, interfaceC2924, executor);
    }
}
