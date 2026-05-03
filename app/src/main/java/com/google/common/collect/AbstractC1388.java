package com.google.common.collect;

import java.util.ListIterator;

/* JADX INFO: renamed from: com.google.common.collect.ʻʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1388<F, T> extends AbstractC1387<F, T> implements ListIterator<T> {
    AbstractC1388(ListIterator<? extends F> listIterator) {
        super(listIterator);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private ListIterator<? extends F> m5077() {
        return C1452.m5224(this.f4610);
    }

    @Override // java.util.ListIterator
    public void add(T t) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return m5077().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return m5077().nextIndex();
    }

    @Override // java.util.ListIterator
    public final T previous() {
        return mo5076(m5077().previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return m5077().previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(T t) {
        throw new UnsupportedOperationException();
    }
}
