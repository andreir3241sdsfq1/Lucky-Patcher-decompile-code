package com.google.common.collect;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.common.collect.ˉˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1413 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static <T> T[] m5120(Object[] objArr, int i, int i2, T[] tArr) {
        return (T[]) Arrays.copyOfRange(objArr, i, i2, tArr.getClass());
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static <T> T[] m5121(T[] tArr, int i) {
        return (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
    }
}
