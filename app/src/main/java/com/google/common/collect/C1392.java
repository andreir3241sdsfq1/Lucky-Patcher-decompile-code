package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.common.collect.ʻˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1392 extends AbstractC1444<Object> implements Serializable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static final C1392 f4611 = new C1392();

    private C1392() {
    }

    @Override // com.google.common.collect.AbstractC1444, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return obj.toString().compareTo(obj2.toString());
    }

    public String toString() {
        return "Ordering.usingToString()";
    }
}
