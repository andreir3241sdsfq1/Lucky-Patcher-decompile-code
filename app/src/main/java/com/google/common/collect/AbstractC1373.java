package com.google.common.collect;

import java.util.NoSuchElementException;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ʻ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1373<E> extends AbstractC1391<E> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final int f4598;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f4599;

    protected AbstractC1373(int i) {
        this(i, 0);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f4599 < this.f4598;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f4599 > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f4599;
        this.f4599 = i + 1;
        return mo5070(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f4599;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f4599 - 1;
        this.f4599 = i;
        return mo5070(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f4599 - 1;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    protected abstract E mo5070(int i);

    protected AbstractC1373(int i, int i2) {
        C2938.m7897(i2, i);
        this.f4598 = i;
        this.f4599 = i2;
    }
}
