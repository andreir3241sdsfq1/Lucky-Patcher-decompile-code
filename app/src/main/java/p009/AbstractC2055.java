package p009;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p005.C1956;
import p005.C1974;

/* JADX INFO: renamed from: ʻˊ.ˈ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2055<T> implements Iterator<T> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C1974 f6316;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    protected final int f6317;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private int f6318;

    protected AbstractC2055(C1956 c1956, int i, int i2) {
        this.f6316 = c1956.m5749(i);
        this.f6317 = i2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f6318 < this.f6317;
    }

    @Override // java.util.Iterator
    public T next() {
        int i = this.f6318;
        if (i >= this.f6317) {
            throw new NoSuchElementException();
        }
        C1974 c1974 = this.f6316;
        this.f6318 = i + 1;
        return mo5808(c1974, i);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: ʻ */
    protected abstract T mo5808(C1974 c1974, int i);

    protected AbstractC2055(C1974 c1974, int i) {
        this.f6316 = c1974;
        this.f6317 = i;
    }
}
