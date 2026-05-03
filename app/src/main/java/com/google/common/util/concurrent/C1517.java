package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.util.concurrent.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1517 {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static final Logger f4791 = Logger.getLogger(C1517.class.getName());

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private C1518 f4792;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f4793;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ˈ$ʻ, reason: contains not printable characters */
    private static final class C1518 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final Runnable f4794;

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        final Executor f4795;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        C1518 f4796;

        C1518(Runnable runnable, Executor executor, C1518 c1518) {
            this.f4794 = runnable;
            this.f4795 = executor;
            this.f4796 = c1518;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static void m5392(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            f4791.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public void m5393(Runnable runnable, Executor executor) {
        C2938.m7896(runnable, "Runnable was null.");
        C2938.m7896(executor, "Executor was null.");
        synchronized (this) {
            try {
                if (this.f4793) {
                    m5392(runnable, executor);
                } else {
                    this.f4792 = new C1518(runnable, executor, this.f4792);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    public void m5394() {
        synchronized (this) {
            try {
                if (this.f4793) {
                    return;
                }
                this.f4793 = true;
                C1518 c1518 = this.f4792;
                C1518 c15182 = null;
                this.f4792 = null;
                while (c1518 != null) {
                    C1518 c15183 = c1518.f4796;
                    c1518.f4796 = c15182;
                    c15182 = c1518;
                    c1518 = c15183;
                }
                while (c15182 != null) {
                    m5392(c15182.f4794, c15182.f4795);
                    c15182 = c15182.f4796;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
