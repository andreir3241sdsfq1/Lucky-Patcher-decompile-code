package com.google.common.collect;

import java.util.Collection;

/* JADX INFO: renamed from: com.google.common.collect.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1412 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static <T> Collection<T> m5118(Iterable<T> iterable) {
        return (Collection) iterable;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static StringBuilder m5119(int i) {
        C1408.m5099(i, "size");
        return new StringBuilder((int) Math.min(((long) i) * 8, 1073741824L));
    }
}
