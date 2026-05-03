package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.util.concurrent.ـ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1529 {

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ـ$ʻ, reason: contains not printable characters */
    static class ExecutorC1530 implements Executor {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        boolean f4801 = true;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final /* synthetic */ Executor f4802;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        final /* synthetic */ AbstractC1496 f4803;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.ـ$ʻ$ʻ, reason: contains not printable characters */
        class RunnableC1531 implements Runnable {

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            final /* synthetic */ Runnable f4804;

            RunnableC1531(Runnable runnable) {
                this.f4804 = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                ExecutorC1530.this.f4801 = false;
                this.f4804.run();
            }
        }

        ExecutorC1530(Executor executor, AbstractC1496 abstractC1496) {
            this.f4802 = executor;
            this.f4803 = abstractC1496;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                this.f4802.execute(new RunnableC1531(runnable));
            } catch (RejectedExecutionException e) {
                if (this.f4801) {
                    this.f4803.mo5374(e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static Executor m5400() {
        return EnumC1515.INSTANCE;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static Executor m5401(Executor executor, AbstractC1496<?> abstractC1496) {
        C2938.m7895(executor);
        C2938.m7895(abstractC1496);
        return executor == m5400() ? executor : new ExecutorC1530(executor, abstractC1496);
    }
}
