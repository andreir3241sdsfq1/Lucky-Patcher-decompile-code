package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractC1496;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.google.common.util.concurrent.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1519<V> extends AbstractC1522<V> {

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ˉ$ʻ, reason: contains not printable characters */
    static abstract class AbstractC1520<V> extends AbstractC1519<V> implements AbstractC1496.InterfaceC1506<V> {
        AbstractC1520() {
        }

        @Override // com.google.common.util.concurrent.AbstractC1496, java.util.concurrent.Future
        public final boolean cancel(boolean z) {
            return super.cancel(z);
        }

        @Override // com.google.common.util.concurrent.AbstractC1496, java.util.concurrent.Future
        public final V get() throws ExecutionException, InterruptedException {
            return (V) super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractC1496, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractC1496, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractC1496, com.google.common.util.concurrent.InterfaceFutureC1527
        /* JADX INFO: renamed from: ʻ */
        public final void mo5368(Runnable runnable, Executor executor) {
            super.mo5368(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractC1496, java.util.concurrent.Future
        public final V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (V) super.get(j, timeUnit);
        }
    }

    AbstractC1519() {
    }
}
