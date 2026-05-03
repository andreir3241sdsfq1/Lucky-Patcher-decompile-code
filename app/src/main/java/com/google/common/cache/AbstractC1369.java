package com.google.common.cache;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.common.cache.ٴ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1369 extends Number {

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static final ThreadLocal<int[]> f4586 = new ThreadLocal<>();

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static final Random f4587 = new Random();

    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    static final int f4588 = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private static final Unsafe f4589;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private static final long f4590;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static final long f4591;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    volatile transient C1371[] f4592;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    volatile transient long f4593;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    volatile transient int f4594;

    /* JADX INFO: renamed from: com.google.common.cache.ٴ$ʻ, reason: contains not printable characters */
    static class C1370 implements PrivilegedExceptionAction<Unsafe> {
        C1370() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Unsafe run() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }
    }

    /* JADX INFO: renamed from: com.google.common.cache.ٴ$ʼ, reason: contains not printable characters */
    static final class C1371 {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private static final Unsafe f4595;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private static final long f4596;

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        volatile long f4597;

        static {
            try {
                Unsafe unsafeM5064 = AbstractC1369.m5064();
                f4595 = unsafeM5064;
                f4596 = unsafeM5064.objectFieldOffset(C1371.class.getDeclaredField("ʻ"));
            } catch (Exception e) {
                throw new Error(e);
            }
        }

        C1371(long j) {
            this.f4597 = j;
        }

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final boolean m5069(long j, long j2) {
            return f4595.compareAndSwapLong(this, f4596, j, j2);
        }
    }

    static {
        try {
            Unsafe unsafeM5064 = m5064();
            f4589 = unsafeM5064;
            f4590 = unsafeM5064.objectFieldOffset(AbstractC1369.class.getDeclaredField("ʼ"));
            f4591 = unsafeM5064.objectFieldOffset(AbstractC1369.class.getDeclaredField("ʽ"));
        } catch (Exception e) {
            throw new Error(e);
        }
    }

    AbstractC1369() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    public static Unsafe m5064() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                return (Unsafe) AccessController.doPrivileged(new C1370());
            }
        } catch (PrivilegedActionException e) {
            throw new RuntimeException("Could not initialize intrinsics", e.getCause());
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    final boolean m5065(long j, long j2) {
        return f4589.compareAndSwapLong(this, f4590, j, j2);
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    final boolean m5066() {
        return f4589.compareAndSwapInt(this, f4591, 0, 1);
    }

    /* JADX INFO: renamed from: ˆ */
    abstract long mo5059(long j, long j2);

    /* JADX WARN: Removed duplicated region for block: B:120:0x0023 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f1 A[SYNTHETIC] */
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void m5067(long r17, int[] r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.AbstractC1369.m5067(long, int[], boolean):void");
    }
}
