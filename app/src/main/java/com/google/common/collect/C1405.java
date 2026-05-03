package com.google.common.collect;

import java.io.Serializable;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ʿʿ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1405 extends AbstractC1444<Comparable> implements Serializable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static final C1405 f4622 = new C1405();

    private C1405() {
    }

    public String toString() {
        return "Ordering.natural()";
    }

    @Override // com.google.common.collect.AbstractC1444
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    public <S extends Comparable> AbstractC1444<S> mo5096() {
        return C1474.f4721;
    }

    @Override // com.google.common.collect.AbstractC1444, java.util.Comparator
    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        C2938.m7895(comparable);
        C2938.m7895(comparable2);
        return comparable.compareTo(comparable2);
    }
}
