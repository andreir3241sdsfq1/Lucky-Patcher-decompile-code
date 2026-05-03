package com.google.common.collect;

import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ﹳﹳ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
final class C1486<E> extends AbstractC1478<E> {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final transient E f4743;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private transient int f4744;

    C1486(E e) {
        this.f4743 = (E) C2938.m7895(e);
    }

    @Override // com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f4743.equals(obj);
    }

    @Override // com.google.common.collect.AbstractC1478, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.f4744;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.f4743.hashCode();
        this.f4744 = iHashCode;
        return iHashCode;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f4743.toString() + ']';
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ʽ */
    int mo5141(Object[] objArr, int i) {
        objArr[i] = this.f4743;
        return i + 1;
    }

    @Override // com.google.common.collect.AbstractC1478, com.google.common.collect.AbstractC1441, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: ˉ */
    public AbstractC1390<E> iterator() {
        return C1452.m5239(this.f4743);
    }

    @Override // com.google.common.collect.AbstractC1478
    /* JADX INFO: renamed from: י */
    AbstractC1447<E> mo5169() {
        return AbstractC1447.m5209(this.f4743);
    }

    @Override // com.google.common.collect.AbstractC1478
    /* JADX INFO: renamed from: ـ */
    boolean mo5268() {
        return this.f4744 != 0;
    }

    C1486(E e, int i) {
        this.f4743 = e;
        this.f4744 = i;
    }
}
