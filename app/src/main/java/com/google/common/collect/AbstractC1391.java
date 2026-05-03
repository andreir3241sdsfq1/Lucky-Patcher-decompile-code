package com.google.common.collect;

import java.util.ListIterator;

/* JADX INFO: renamed from: com.google.common.collect.ʻˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1391<E> extends AbstractC1390<E> implements ListIterator<E> {
    protected AbstractC1391() {
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void add(E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void set(E e) {
        throw new UnsupportedOperationException();
    }
}
