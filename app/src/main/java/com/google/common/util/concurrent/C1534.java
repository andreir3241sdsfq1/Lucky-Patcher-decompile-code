package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.google.common.util.concurrent.ᴵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1534 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    public static <V> V m5403(Future<V> future) throws ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
    }
}
