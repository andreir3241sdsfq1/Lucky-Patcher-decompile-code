package p009;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: ʻˊ.ʾ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2048<T> extends AbstractSet<T> {

    /* JADX INFO: renamed from: ʻˊ.ʾ$ʻ, reason: contains not printable characters */
    class C2049 implements Iterator<T> {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        int f6303 = 0;

        C2049() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6303 < AbstractC2048.this.size();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            AbstractC2048 abstractC2048 = AbstractC2048.this;
            int i = this.f6303;
            this.f6303 = i + 1;
            return (T) abstractC2048.mo5750(i);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<T> iterator() {
        return new C2049();
    }

    /* JADX INFO: renamed from: ʼ */
    public abstract T mo5750(int i);
}
