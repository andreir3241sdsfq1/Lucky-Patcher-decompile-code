package com.google.common.collect;

import java.io.Serializable;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ᵢᵢ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1480<T> extends AbstractC1444<T> implements Serializable {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final AbstractC1444<? super T> f4735;

    C1480(AbstractC1444<? super T> abstractC1444) {
        this.f4735 = (AbstractC1444) C2938.m7895(abstractC1444);
    }

    @Override // com.google.common.collect.AbstractC1444, java.util.Comparator
    public int compare(T t, T t2) {
        return this.f4735.compare(t2, t);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1480) {
            return this.f4735.equals(((C1480) obj).f4735);
        }
        return false;
    }

    public int hashCode() {
        return -this.f4735.hashCode();
    }

    public String toString() {
        return this.f4735 + ".reverse()";
    }

    @Override // com.google.common.collect.AbstractC1444
    /* JADX INFO: renamed from: ˆ */
    public <S extends T> AbstractC1444<S> mo5096() {
        return this.f4735;
    }
}
