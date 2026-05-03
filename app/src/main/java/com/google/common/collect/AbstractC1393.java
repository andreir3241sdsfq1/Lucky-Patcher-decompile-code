package com.google.common.collect;

import java.util.NoSuchElementException;
import p077.C2938;

/* JADX INFO: renamed from: com.google.common.collect.ʼ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1393<T> extends AbstractC1390<T> {
    private T next;
    private EnumC1395 state = EnumC1395.NOT_READY;

    /* JADX INFO: renamed from: com.google.common.collect.ʼ$ʻ, reason: contains not printable characters */
    static /* synthetic */ class C1394 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        static final /* synthetic */ int[] f4612;

        static {
            int[] iArr = new int[EnumC1395.values().length];
            f4612 = iArr;
            try {
                iArr[EnumC1395.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4612[EnumC1395.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ʼ$ʼ, reason: contains not printable characters */
    private enum EnumC1395 {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected AbstractC1393() {
    }

    private boolean tryToComputeNext() {
        this.state = EnumC1395.FAILED;
        this.next = computeNext();
        if (this.state == EnumC1395.DONE) {
            return false;
        }
        this.state = EnumC1395.READY;
        return true;
    }

    protected abstract T computeNext();

    protected final T endOfData() {
        this.state = EnumC1395.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C2938.m7900(this.state != EnumC1395.FAILED);
        int i = C1394.f4612[this.state.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            return tryToComputeNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.state = EnumC1395.NOT_READY;
        T t = this.next;
        this.next = null;
        return t;
    }

    public final T peek() {
        if (hasNext()) {
            return this.next;
        }
        throw new NoSuchElementException();
    }
}
