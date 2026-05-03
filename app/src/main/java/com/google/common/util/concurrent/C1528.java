package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: com.google.common.util.concurrent.י, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C1528<V> extends FutureTask<V> implements InterfaceFutureC1527<V> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C1517 f4800;

    C1528(Callable<V> callable) {
        super(callable);
        this.f4800 = new C1517();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public static <V> C1528<V> m5399(Callable<V> callable) {
        return new C1528<>(callable);
    }

    @Override // java.util.concurrent.FutureTask
    protected void done() {
        this.f4800.m5394();
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC1527
    /* JADX INFO: renamed from: ʻ */
    public void mo5368(Runnable runnable, Executor executor) {
        this.f4800.m5393(runnable, executor);
    }
}
