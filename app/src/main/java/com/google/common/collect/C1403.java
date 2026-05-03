package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.ʾʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public final class C1403 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static Object m5091(Object obj, int i) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static Object[] m5092(Object... objArr) {
        return m5093(objArr, objArr.length);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static Object[] m5093(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            m5091(objArr[i2], i2);
        }
        return objArr;
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    public static <T> T[] m5094(T[] tArr, int i) {
        return (T[]) C1413.m5121(tArr, i);
    }
}
