package com.google.common.collect;

import java.util.Iterator;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ʻʽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1387<F, T> implements Iterator<T> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final Iterator<? extends F> f4610;

    AbstractC1387(Iterator<? extends F> it) {
        this.f4610 = (Iterator) C2938.m7895(it);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4610.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return mo5076(this.f4610.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f4610.remove();
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    abstract T mo5076(F f);
}
