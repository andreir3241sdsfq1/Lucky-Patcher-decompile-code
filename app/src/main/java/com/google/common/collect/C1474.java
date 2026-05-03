package com.google.common.collect;

import java.io.Serializable;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ᵎᵎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1474 extends AbstractC1444<Comparable> implements Serializable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static final C1474 f4721 = new C1474();

    private C1474() {
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    @Override // com.google.common.collect.AbstractC1444
    /* JADX INFO: renamed from: ˆ */
    public <S extends Comparable> AbstractC1444<S> mo5096() {
        return AbstractC1444.m5197();
    }

    @Override // com.google.common.collect.AbstractC1444, java.util.Comparator
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        C2938.m7895(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }
}
