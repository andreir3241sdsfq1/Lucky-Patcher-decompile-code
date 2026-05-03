package p009;

import java.util.AbstractSet;
import p005.C1956;
import p005.C1974;

/* JADX INFO: renamed from: ʻˊ.ˎ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2060<T> extends AbstractSet<T> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C1956 f6328;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f6329;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f6330;

    /* JADX INFO: renamed from: ʻˊ.ˎ$ʻ, reason: contains not printable characters */
    class C2061 extends AbstractC2055<T> {
        C2061(C1956 c1956, int i, int i2) {
            super(c1956, i, i2);
        }

        @Override // p009.AbstractC2055
        /* JADX INFO: renamed from: ʻ */
        protected T mo5808(C1974 c1974, int i) {
            return (T) AbstractC2060.this.mo5709(c1974, i);
        }
    }

    public AbstractC2060(C1956 c1956, int i, int i2) {
        this.f6328 = c1956;
        this.f6329 = i;
        this.f6330 = i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f6330;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC2055<T> iterator() {
        return new C2061(this.f6328, this.f6329, this.f6330);
    }

    /* JADX INFO: renamed from: ʽ */
    protected abstract T mo5709(C1974 c1974, int i);
}
