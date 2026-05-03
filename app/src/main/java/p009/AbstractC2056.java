package p009;

import java.util.AbstractSequentialList;
import p005.C1956;
import p005.C1974;

/* JADX INFO: renamed from: ʻˊ.ˉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2056<T> extends AbstractSequentialList<T> {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final C1956 f6319;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final int f6320;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private final int f6321;

    /* JADX INFO: renamed from: ʻˊ.ˉ$ʻ, reason: contains not printable characters */
    class C2057 extends AbstractC2058<T> {
        C2057(C1956 c1956, int i, int i2) {
            super(c1956, i, i2);
        }

        @Override // p009.AbstractC2058
        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        protected T mo5816(C1974 c1974, int i) {
            return (T) AbstractC2056.this.mo5768(c1974, i);
        }
    }

    public AbstractC2056(C1956 c1956, int i, int i2) {
        this.f6319 = c1956;
        this.f6320 = i;
        this.f6321 = i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f6321;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC2058<T> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC2058<T> listIterator(int i) {
        C2057 c2057 = new C2057(this.f6319, this.f6320, this.f6321);
        for (int i2 = 0; i2 < i; i2++) {
            c2057.next();
        }
        return c2057;
    }

    /* JADX INFO: renamed from: ʾ */
    protected abstract T mo5768(C1974 c1974, int i);
}
