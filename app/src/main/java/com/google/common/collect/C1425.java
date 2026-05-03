package com.google.common.collect;

import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ˎˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
class C1425<E> extends AbstractC1447<E> {

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static final AbstractC1447<Object> f4638 = new C1425(new Object[0], 0);

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final transient Object[] f4639;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private final transient int f4640;

    C1425(Object[] objArr, int i) {
        this.f4639 = objArr;
        this.f4640 = i;
    }

    @Override // java.util.List
    public E get(int i) {
        C2938.m7893(i, this.f4640);
        return (E) this.f4639[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f4640;
    }

    @Override // com.google.common.collect.AbstractC1447, com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    int mo5141(Object[] objArr, int i) {
        System.arraycopy(this.f4639, 0, objArr, i, this.f4640);
        return i + this.f4640;
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    Object[] mo5142() {
        return this.f4639;
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    int mo5143() {
        return this.f4640;
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ˆ, reason: contains not printable characters */
    int mo5144() {
        return 0;
    }

    @Override // com.google.common.collect.AbstractC1441
    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    boolean mo5145() {
        return false;
    }
}
