package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1414<T> extends AbstractC1444<T> implements Serializable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final Comparator<T> f4630;

    C1414(Comparator<T> comparator) {
        this.f4630 = (Comparator) C2938.m7895(comparator);
    }

    @Override // com.google.common.collect.AbstractC1444, java.util.Comparator
    public int compare(T t, T t2) {
        return this.f4630.compare(t, t2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1414) {
            return this.f4630.equals(((C1414) obj).f4630);
        }
        return false;
    }

    public int hashCode() {
        return this.f4630.hashCode();
    }

    public String toString() {
        return this.f4630.toString();
    }
}
