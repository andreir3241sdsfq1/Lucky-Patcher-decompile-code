package com.google.common.cache;

import java.util.concurrent.atomic.AtomicLong;
import p077.InterfaceC2957;

/* JADX INFO: renamed from: com.google.common.cache.ˋ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1355 {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static final InterfaceC2957<InterfaceC1354> f4578;

    /* JADX INFO: renamed from: com.google.common.cache.ˋ$ʻ, reason: contains not printable characters */
    static class C1356 implements InterfaceC2957<InterfaceC1354> {
        C1356() {
        }

        @Override // p077.InterfaceC2957
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InterfaceC1354 get() {
            return new C1359();
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˋ$ʼ, reason: contains not printable characters */
    static class C1357 implements InterfaceC2957<InterfaceC1354> {
        C1357() {
        }

        @Override // p077.InterfaceC2957
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InterfaceC1354 get() {
            return new C1358(null);
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ˋ$ʽ, reason: contains not printable characters */
    private static final class C1358 extends AtomicLong implements InterfaceC1354 {
        private C1358() {
        }

        @Override // com.google.common.cache.InterfaceC1354
        /* JADX INFO: renamed from: ʻ */
        public void mo5054() {
            getAndIncrement();
        }

        @Override // com.google.common.cache.InterfaceC1354
        /* JADX INFO: renamed from: ʼ */
        public void mo5055(long j) {
            getAndAdd(j);
        }

        /* synthetic */ C1358(C1356 c1356) {
            this();
        }
    }

    static {
        InterfaceC2957<InterfaceC1354> c1357;
        try {
            new C1359();
            c1357 = new C1356();
        } catch (Throwable unused) {
            c1357 = new C1357();
        }
        f4578 = c1357;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static InterfaceC1354 m5056() {
        return f4578.get();
    }
}
