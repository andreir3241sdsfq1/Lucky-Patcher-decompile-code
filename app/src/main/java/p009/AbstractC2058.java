package p009;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import p005.C1956;
import p005.C1974;

/* JADX INFO: renamed from: ʻˊ.ˊ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2058<T> implements ListIterator<T> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private C1974 f6323;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected final int f6324;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f6325;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private int f6326;

    protected AbstractC2058(C1956 c1956, int i, int i2) {
        this.f6323 = c1956.m5749(i);
        this.f6325 = i;
        this.f6324 = i2;
    }

    @Override // java.util.ListIterator
    public void add(T t) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f6326 < this.f6324;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f6326 > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public T next() {
        int i = this.f6326;
        if (i >= this.f6324) {
            throw new NoSuchElementException();
        }
        C1974 c1974 = this.f6323;
        this.f6326 = i + 1;
        return mo5816(c1974, i);
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f6326;
    }

    @Override // java.util.ListIterator
    public T previous() {
        int i = this.f6326 - 1;
        this.f6323.m5706(this.f6325);
        this.f6326 = 0;
        while (true) {
            int i2 = this.f6326;
            if (i2 >= i) {
                C1974 c1974 = this.f6323;
                this.f6326 = i2 + 1;
                return mo5816(c1974, i2);
            }
            C1974 c19742 = this.f6323;
            this.f6326 = i2 + 1;
            mo5816(c19742, i2);
        }
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f6326 - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public void set(T t) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: ʻ */
    protected abstract T mo5816(C1974 c1974, int i);
}
