package com.google.common.collect;

import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1408 {
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static void m5098(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static int m5099(int i, String str) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static void m5100(boolean z) {
        C2938.m7901(z, "no calls to next() since the last call to remove()");
    }
}
