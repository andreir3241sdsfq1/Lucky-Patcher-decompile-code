package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.common.collect.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1402<T> extends AbstractC1390<T> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private T f4621;

    protected AbstractC1402(T t) {
        this.f4621 = t;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4621 != null;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        try {
            T t = this.f4621;
            this.f4621 = mo4971(t);
            return t;
        } catch (Throwable th) {
            this.f4621 = mo4971(this.f4621);
            throw th;
        }
    }

    /* JADX INFO: renamed from: ʻ */
    protected abstract T mo4971(T t);
}
